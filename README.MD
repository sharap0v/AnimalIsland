<div class="article-head"><div class="article-head__avatar"><div class="avatar avatar--xl svelte-71i5gb" title="undefined"></div></div>
            <div class="article-head__info"><h1 class="article-head__title">Задание на итоговый проект модуля 2</h1>
              <div class="article-head__meta"><div class="lecture-source-meta"><div class="lecture-source-meta__quest"><span class="lecture-source-meta__link">Модуль 2. Java Core</span></div>
                  <div class="lecture-source-meta__level"><span class="lecture-source-meta__link"><span>20 уровень</span>
                    </span>,
                    <span class="lecture-source-meta__link"><span>0 лекция</span></span></div></div></div>
              <div class="article-head__extra"><div class="article-head__status"><div class="lecture-status lecture-status--assigned">Открыта</div></div></div></div></div></div></div>
    <div class="article__content container-narrow"><div slot="content"><div class="content lecture-content"><p>Твоя задача — запрограммировать модель острова с изменяемыми параметрами, состоящую из массива локаций (например, 100х20 клеток). Локации будут заполнены растительностью и животными. Животные могут:</p> 
<ul> 
 <li>есть растения и/или других животных (если в их локации есть подходящая еда),</li> 
 <li>передвигаться (в соседние локации),</li> 
 <li>размножаться (при наличии пары в их локации),</li> 
 <li>умирать от голода или быть съеденными.</li> 
</ul> 
<h2>ООП</h2> 
<p>Создавая разнообразие животных, нужно по максимуму использовать ООП: все виды будут происходить от одного абстрактного класса Animal, который будет содержать поведение, общее для всех животных. Если у конкретных животных будут особенности питания, размножения, передвижения и т. д., то для них нужно будет переопределить методы класса Animal.</p> 
<h3>Что нужно сделать:</h3> 
<p>1. Создай иерархию классов: </p> 
<ul> 
 <li><p><span class="code"><span class="text-green"><span class="text-bold">Хищник</span></span></span>: <span class="code"><span class="text-green">Волк</span></span>, <span class="code"><span class="text-green">Удав</span></span>, <span class="code"><span class="text-green">Лиса</span></span>, <span class="code"><span class="text-green">Медведь</span></span>, <span class="code"><span class="text-green">Орел</span></span></p></li> 
 <li><p><span class="code"><span class="text-green"><span class="text-bold">Травоядные</span></span></span>: <span class="code"><span class="text-green">Лошадь</span></span>, <span class="code"><span class="text-green">Олень</span></span>, <span class="code"><span class="text-green">Кролик</span></span>, <span class="code"><span class="text-green">Мышь</span></span>, <span class="code"><span class="text-green">Коза</span></span>, <span class="code"><span class="text-green">Овца</span></span>, <span class="code"><span class="text-green">Кабан</span></span>, <span class="code"><span class="text-green">Буйвол</span></span>, <span class="code"><span class="text-green">Утка</span></span>, <span class="code"><span class="text-green">Гусеница</span></span></p></li> 
 <li><p><span class="code"><span class="text-green"><span class="text-bold">Растения</span></span></span></p></li> 
</ul> 
<img data-max-width="512" data-id="62e0b26b-4ea0-4858-83e7-a3c1d7c019ef" data-src="https://cdn.javarush.com/images/article/62e0b26b-4ea0-4858-83e7-a3c1d7c019ef/original.png" alt=""> 
<p>В таблице ниже приведено, с какой вероятностью животное съедает "пищу", если они находятся на одной клетке. Давай посмотрим на ситуацию "волк ест кролика". В таблице число 60. Это означает, что волк может съесть кролика, если они на одной клетке, с вероятностью 60%. Нужно использовать многопоточный <span class="code text-orange">random</span>.</p><div class="featured-content" data-featured-id="19">
</div> 
<div class="table-container"><table> 
 <tbody> 
  <tr> 
   <th></th> 
   <th>Волк</th> 
   <th>Удав</th> 
   <th>Лиса</th> 
   <th>Медведь</th> 
   <th>Орел</th> 
   <th>Лошадь</th> 
   <th>Олень</th> 
   <th>Кролик</th> 
   <th>Мышь</th> 
   <th>Коза</th> 
   <th>Овца</th> 
   <th>Кабан</th> 
   <th>Буйвол</th> 
   <th>Утка</th> 
   <th>Гусеница</th> 
   <th>Растения</th> 
  </tr> 
  <tr> 
   <th>Волк</th> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>10</td> 
   <td>15</td> 
   <td>60</td> 
   <td>80</td> 
   <td>60</td> 
   <td>70</td> 
   <td>15</td> 
   <td>10</td> 
   <td>40</td> 
   <td>0</td> 
   <td>0</td> 
  </tr> 
  <tr> 
   <th>Удав</th> 
   <td>0</td> 
   <td>-</td> 
   <td>15</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>20</td> 
   <td>40</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>10</td> 
   <td>0</td> 
   <td>0</td> 
  </tr> 
  <tr> 
   <th>Лиса</th> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>70</td> 
   <td>90</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>60</td> 
   <td>40</td> 
   <td>0</td> 
  </tr> 
  <tr> 
   <th>Медведь</th> 
   <td>0</td> 
   <td>80</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>40</td> 
   <td>80</td> 
   <td>80</td> 
   <td>90</td> 
   <td>70</td> 
   <td>70</td> 
   <td>50</td> 
   <td>20</td> 
   <td>10</td> 
   <td>0</td> 
   <td>0</td> 
  </tr> 
  <tr> 
   <th>Орел</th> 
   <td>0</td> 
   <td>0</td> 
   <td>10</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>90</td> 
   <td>90</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>80</td> 
   <td>0</td> 
   <td>0</td> 
  </tr> 
  <tr> 
   <th>Лошадь</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Олень</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Кролик</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Мышь</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>90</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Коза</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Овца</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Кабан</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>50</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>90</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Буйвол</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>0</td> 
   <td>0</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Утка</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>90</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Гусеница</th> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>0</td> 
   <td>-</td> 
   <td>100</td> 
  </tr> 
 </tbody> 
</table></div> 
<p>Характеристики животных:</p> 
<div class="table-container"><table> 
 <tbody> 
  <tr> 
   <th></th> 
   <th>Вес одного животного, кг</th> 
   <th>Максимальное количество животных этого вида на одной клетке</th> 
   <th>Скорость перемещения, не более чем, клеток за ход</th> 
   <th>Сколько килограммов пищи нужно животному для полного насыщения</th> 
  </tr> 
  <tr> 
   <th>Волк</th> 
   <td>50</td> 
   <td>30</td> 
   <td>3</td> 
   <td>8</td> 
  </tr> 
  <tr> 
   <th>Удав</th> 
   <td>15</td> 
   <td>30</td> 
   <td>1</td> 
   <td>3</td> 
  </tr> 
  <tr> 
   <th>Лиса</th> 
   <td>8</td> 
   <td>30</td> 
   <td>2</td> 
   <td>2</td> 
  </tr> 
  <tr> 
   <th>Медведь</th> 
   <td>500</td> 
   <td>5</td> 
   <td>2</td> 
   <td>80</td> 
  </tr> 
  <tr> 
   <th>Орел</th> 
   <td>6</td> 
   <td>20</td> 
   <td>3</td> 
   <td>1</td> 
  </tr> 
  <tr> 
   <th>Лошадь</th> 
   <td>400</td> 
   <td>20</td> 
   <td>4</td> 
   <td>60</td> 
  </tr> 
  <tr> 
   <th>Олень</th> 
   <td>300</td> 
   <td>20</td> 
   <td>4</td> 
   <td>50</td> 
  </tr> 
  <tr> 
   <th>Кролик</th> 
   <td>2</td> 
   <td>150</td> 
   <td>2</td> 
   <td>0,45</td> 
  </tr> 
  <tr> 
   <th>Мышь</th> 
   <td>0.05</td> 
   <td>500</td> 
   <td>1</td> 
   <td>0.01</td> 
  </tr> 
  <tr> 
   <th>Коза</th> 
   <td>60</td> 
   <td>140</td> 
   <td>3</td> 
   <td>10</td> 
  </tr> 
  <tr> 
   <th>Овца</th> 
   <td>70</td> 
   <td>140</td> 
   <td>3</td> 
   <td>15</td> 
  </tr> 
  <tr> 
   <th>Кабан</th> 
   <td>400</td> 
   <td>50</td> 
   <td>2</td> 
   <td>50</td> 
  </tr> 
  <tr> 
   <th>Буйвол</th> 
   <td>700</td> 
   <td>10</td> 
   <td>3</td> 
   <td>100</td> 
  </tr> 
  <tr> 
   <th>Утка</th> 
   <td>1</td> 
   <td>200</td> 
   <td>4</td> 
   <td>0,15</td> 
  </tr> 
  <tr> 
   <th>Гусеница</th> 
   <td>0.01</td> 
   <td>1000</td> 
   <td>0</td> 
   <td>0</td> 
  </tr> 
  <tr> 
   <th>Растения</th> 
   <td>1</td> 
   <td>200</td> 
   <td>N/A</td> 
   <td>N/A</td> 
  </tr> 
 </tbody> 
</table></div> 
<p>2. У животного должны быть методы: <span class="code text-orange">покушать</span>, <span class="code text-orange">размножиться</span>, <span class="code text-orange">выбрать направление передвижения</span>.</p> 
<p>3. В классах травоядного и хищника можно реализовать метод <span class="code text-orange">покушать</span>. Но обрати внимание, есть травоядное <span class="code"><span class="text-green">утка</span></span>, которое ест <span class="code"><span class="text-green">гусеницу</span></span>.</p> 
<p>4. В конкретных классах того или иного вида можно дорабатывать все методы под особенности животного.</p> 
<p>5. Должно быть создано минимум 10 видов травоядных и 5 видов хищников (описаны в п. 1).</p> 
<h2>Многопоточность</h2> 
<p>Конечно, можно написать всю программу в одном потоке, используя только циклы. Но нам нужно практически поработать с многопоточностью, поэтому обязательно нужно использовать потоки и пулы потоков. Один <span class="text-green">scheduled</span> пул — для запуска по расписанию задания роста растений, задания жизненного цикла животных, и задания вывода статистики по системе. Как вариант, можно выводить статистику в одном задании с растениями или животными. Внутри задания жизненного цикла животных можно использовать еще один пул потоков — обычный. Какие задачи отдавать на выполнение этому пулу — решай самостоятельно. </p> 
<div class="table-container"><table> 
 <tbody> 
  <tr> 
   <td> <p><span class="text-bold">Обязательная часть задания:</span></p> 
    <ul> 
     <li>Иерархия животных (ООП)</li> 
     <li>Поведение животных</li> 
     <li>Многопоточность</li> 
     <li>Статистика по состоянию острова на каждом такте (в консоль)</li> 
    </ul> <p><span class="text-bold">Опциональная часть задания:</span></p> 
    <ul> 
     <li>Вынести параметры в одно место, чтоб было удобно управлять “симуляцией”</li> 
     <li>Графика вместо консольной статистики. Это может быть как псевдо-графика в консоли, так и JavaFX, Swing…</li> 
     <li>Добавь другие факторы, которые могут влиять на симуляцию: 
      <ul> 
       <li>больше видов животных</li> 
       <li>разные виды растений</li> 
       <li>кастомное поведение для группы животных (к примеру, волки охотятся и передвигаются не по одному, а стаей)</li> 
       <li>рельеф на земле, в том числе река, которая препятствует передвижению некоторых животных</li> 
      </ul> </li> 
    </ul> </td> 
  </tr> 
 </tbody> 
</table></div> 
<h4>О параметрах (если решишь делать)</h4> 
<p>Чтобы при запуске программы было удобно менять различные ее параметры (размер острова, максимально допустимое количество растений/животных в одной клетке, вероятность передвижения того или иного вида животных, количество приплода у различных видов и т. д.), нужно все эти параметры вынести куда-то, например, в отдельный класс. Должна быть возможность изменять следующие параметры:</p> 
<ul> 
 <li>размер острова</li> 
 <li>длительность такта симуляции</li> 
 <li>количество животных каждого вида на старте симуляции</li> 
 <li>условие остановки симуляции (например, умерли все животные)</li> 
 <li>количество детенышей у каждого вида животных</li> 
</ul> 
<h4>Юникод (если решишь делать псевдографику)</h4> 
<p>Для изображения животных можно использовать юникод символы: 🐃, 🐻, 🐎, 🦌, 🐗, 🐑, 🐐, 🐺, 🐍, 🦊, 🦅, 🐇, 🦆, 🐁, 🐛.</p> 
<p><em>Проект проверяется во время прохождения его группой</em></p>