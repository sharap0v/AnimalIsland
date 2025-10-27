package com.ssz.animalisland.AnimalIslandEssence;


import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;

import java.io.File;
import java.lang.annotation.Annotation;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.*;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class EssenceScanner {
    //немного черной магии для универсального подхода и обеспечения простоты добавления новых классов
    public static List<Class<?>> getClassesWithEssenceSettings(String packageName, Class<? extends Annotation> c) {

        List<Class<?>> annotatedClasses = new ArrayList<>();
        List<Class<?>> allClasses = getClassesInPackage(packageName);
        for (Class<?> clazz : allClasses) {
            //проходимся по всем классам в пакете в поиске класса с нужной аннотацией
            if (clazz.isAnnotationPresent(c)) {
                annotatedClasses.add(clazz);
            }
        }
        return annotatedClasses;
    }

    public static List<Class<?>> getClassesInPackage(String packageName) {
        List<Class<?>> classes = new ArrayList<>();
        try {
            // у текущей нити получаем класлоадер
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            // так как в java пакеты называются так com.ssz.animalisland.AnimalIslandEssence
            //заменяем на / стандартный символ для URL
            String path = packageName.replace('.', '/');
            //получаем структуру данных в которой есть итератор
            Enumeration<URL> resources = classLoader.getResources(path);

            while (resources.hasMoreElements()) {
                URL resource = resources.nextElement();
                //в нашем случае он один классы вне пакета он не найдет
                if (resource.getProtocol().equals("file")) {
                    //для того чтобы работало в IDE
                    findClassesInDirectory(new File(resource.getFile()), packageName, classes);
                } else if (resource.getProtocol().equals("jar")) {
                    //для того чтобы работало в собранном jar
                    findClassesInJar(resource, packageName, classes);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();// очень хочется стектрейс
        }
        return classes;
    }

    //кусок нагугленного кода
    private static void findClassesInDirectory(File directory, String packageName, List<Class<?>> classes) {
        if (!directory.exists()) return;
        //используем java.io и получаем список файлов
        File[] files = directory.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                //используем рекурсию если директория
                findClassesInDirectory(file, packageName + "." + file.getName(), classes);
            } else if (file.getName().endsWith(".class")) {
                //загружаем класс если это файл используем путь com.ssz.animalisland.AnimalIslandEssence так как это путь в пакете

                //убираем .class с имени
                String className = packageName + '.' +
                        file.getName().substring(0, file.getName().length() - 6);

                loadClass(className, classes);
            }
        }
    }
    //еще кусок нагугленного кода
    private static void findClassesInJar(URL jarUrl, String packageName, List<Class<?>> classes) {
        try {
            //используем класс JarFile для работы с Jar архивом
            JarFile jar = ((JarURLConnection) jarUrl.openConnection()).getJarFile();
            Enumeration<JarEntry> entries = jar.entries();
            String packagePath = packageName.replace('.', '/');

            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                String entryName = entry.getName();

                if (entryName.endsWith(".class") && entryName.startsWith(packagePath)) {
                    String className = entryName.replace('/', '.')
                            .substring(0, entryName.length() - 6);
                    loadClass(className, classes);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void loadClass(String className, List<Class<?>> classes) {
        try {
            // загружаем класс по полному имени com.ssz.animalisland.AnimalIslandEssence.Animals.Predators.Fox
            Class<?> clazz = Class.forName(className);
            classes.add(clazz);
        } catch (ClassNotFoundException | NoClassDefFoundError |
                 ExceptionInInitializerError ignored) {
            // Игнорируем классы, которые не могут быть загружены
        }
    }
}