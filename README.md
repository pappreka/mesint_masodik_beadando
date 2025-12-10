# Mesterséges Intelligencia Alapok II. Beadandó

**A táblázat kitöltése kötelező:**

|                     |                    |
| ------------------- | ------------------ |
| Név                 | Papp Réka    |
| Neptun              | JDMZZK            |
| Eltöltött idő (óra) | 20              |
| Mi volt éredekes?   | Semmi             |
| Mi volt unalmas?    | A futtatás              |
| Mi volt nehéz?      | Táblázatokat csinálni |

[**A feladat leírása**](feladat.pdf).

# Algoritmus(ok) ismertetése
1. Kromoszóma-reprezentáció:
 - Folytonos függvényeknél: A kromoszóma egy többdimenziós valós vektor, amely a függvény bemeneti értékeit tartalmazza.
 - TSP esetén: A kromoszóma egy város-sorrend (permutáció), amely a bejárandó útvonalat reprezentálja.

2. Fitnesz és célfüggvény:
 - Az algoritmus minimális értéket keres, de mivel a GA maximálásra épül, ezért a célfüggvény értékéből olyan fitnesz kerül kiszámításra, amely nagyobb értéket ad a jobb megoldásoknak.

3. A GA fő lépései:
 - Minden probléma esetén ugyanaz a folyamat ismétlődik
     - Inicializáció:
             - A kezdeti populáció véletlenül jön létre (valós számok vagy permutációk).
     - Generációs ciklus:
             - A populációból kiválasztjuk a legjobb megoldást.
             - Szelekció: különböző módszerekkel (pl. rulettkerék, versenyeztetés) választunk szülőket.
             - Keresztezés: a szülőkből új utódok jönnek létre (pl. egy- vagy többpontos keresztezés, uniform keresztezés; TSP-nél útvonalmegőrző operátor).
             - Mutáció: kis módosítás a kromoszómán (valós vektorokon kismértékű változtatás, TSP-ben swap mutáció).
             - Túlélési stratégia: a régi és új populációból kiválasztjuk, kik maradnak meg a következő generációra.
             - Elitizmus (opcionális): a legjobb egyed automatikusan továbbjut.
     - Leállási feltétel:
             - Lehet fix generációszám, javulás hiánya vagy a populáció homogenizálódása.
     - Eredmények mentése:
             - Minden futás után rögzítjük a paramétereket, a legjobb értéket, a kezdő értéket és a futási időt.
   
4. Szelekciós módszerek:
 - Relatív (rulettkerék) szelekció: A jobb megoldások nagyobb eséllyel kerülnek kiválasztásra.
 - Versenyeztetés: Több véletlenül kiválasztott egyed közül a legjobb jut tovább.
 - Ezek különböző nyomást gyakorolnak a populációra, gyorsabb vagy lassabb konvergenciát eredményezve.

5. Mutáció és keresztezés:
 - Valós vektoroknál: Egyszerű pontmutáció és klasszikus keresztezési módszerek (egy-, két-, többpontos, uniform, illetve speciális utak összekapcsolása).
 - TSP-ben:
    - Mutáció: városok felcserélése.
    - Keresztezés: útvonal érvényességét megőrző operátor, amely a szülők sorrendjeit kombinálja.

6. Túlélési stratégiák:
 - A túlélők kiválasztása történhet:
    - fitneszarányosan,
    - rangsor alapján,
    - diverzitást fenntartva.
 - Ez szabályozza, mennyire gyorsan zsugorodik össze a populáció egyetlen megoldás köré.

7. Kimenetek és kiértékelés:
 - Minden futás után mérjük és rögzítjük:
    - a generációk számát,
    - a populációméretet,
    - a mutáció és keresztezés beállításait,
    - a szelekció és túlélési stratégiákat,
    - az elitizmus állapotát,
    - a kezdeti és végső legjobb értéket,
    - a futási időt.
 - Ezek alapján vizsgálható:
    - hogyan hatnak a paraméterek a konvergenciára,
    - mely beállítások gyorsabbak vagy pontosabbak,
    - milyen kompromisszum van futási idő és eredmény között.

8. TSP-specifikus megjegyzés:
 - A TSP-re a GA különösen alkalmas, mert:
    - a keresési tér rendkívül nagy,
    - a probléma diszkrét permutációkra épül,
    - speciális crossover és mutáció szükséges az érvényes útvonalak megtartásához,
    - a különböző paraméterek és stratégiák látványosan eltérő eredményeket adhatnak.

# Futási eredmények
Rastrigin 2D - Konvergencia vizsgálat
| G | K  | L   | Mut | Cross | Selection           | Survival         | Crossover          | Elit | Start                           | Eredmény                       | t        |
|---|----|-----|-----|-------|---------------------|------------------|--------------------|------|----------------------------------|----------------------------------|----------|
| 5 | 20 | 1.0 | 0.3 | 0.9   | TournamentSelection | RankSurvival     | OnePointCrossover  | Nem  | f(-2.2800,-2.3031)=16.599007     | f(-0.0020,-0.0034)=0.001481     | 0.010947 |
|20 |  5 | 0.5 | 0.3 | 0.9   | TournamentSelection | RelativeSurvival | UniformCrossover   | Nem  | f(-2.8751,-0.0173)=16.259322     | f(-0.0026,-0.0008)=0.000760     | 0.007984 |
|10 |  5 | 2.0 | 0.3 | 0.9   | RouletteSelection   | DiversitySurvival| MultiPointCrossover| Igen | f(-1.9324,0.2899)=5.208518       | f(-0.0001,-0.0020)=0.000004     | 0.009230 |
|10 | 20 | 1.5 | 0.3 | 0.9   | RouletteSelection   | RelativeSurvival | UniformCrossover   | Nem  | f(2.0134,-1.0700)=6.465110       | f(-0.9952,0.0008)=0.992865      | 0.011623 |
|20 | 10 | 1.5 | 0.3 | 0.9   | RouletteSelection   | RelativeSurvival | TwoPointCrossover  | Nem  | f(-3.0100,1.1000)=20.777901      | f(-0.9998,0.0054)=1.001199      | 0.002580 |
| 5 | 20 | 1.0 | 0.3 | 0.9   | RouletteSelection   | RankSurvival     | MultiPointCrossover| Igen | f(0.1024,-3.2981)=10.910292      | f(-0.0071,-0.0057)=0.000085     | 0.006495 |
|50 | 20 | 1.5 | 0.3 | 0.9   | RouletteSelection   | RelativeSurvival | TwoPointCrossover  | Nem  | f(1.9044,-2.0603)=9.306064       | f(-0.9900,-0.0003)=0.980100     | 0.040744 |
|50 | 50 | 2.0 | 0.3 | 0.9   | RouletteSelection   | RelativeSurvival | UniformCrossover   | Nem  | f(-0.9894,0.0462)=1.998347       | f(-0.9952,-0.0037)=0.990575     | 0.022213 |
|10 |  5 | 1.5 | 0.3 | 0.9   | RouletteSelection   | NaturalSelection | MultiPointCrossover| Nem  | f(1.0158,0.9994)=2.996622        | f(-0.0012,-0.0031)=0.000012     | 0.001005 |
|20 | 20 | 1.0 | 0.3 | 0.9   | RouletteSelection   | RankSurvival     | OnePointCrossover  | Nem  | f(-0.9000,1.1500)=5.070292       | f(-0.0042,-0.9988)=0.997606     | 0.007105 |

Rastrigin 2D - Mutáció, Rekombináció vizsgálata
| G  | K   | L   | Mut | Cross | Selection           | Survival             | Crossover           | Elit | Start                                 | Eredmény                               | t         |
|----|-----|-----|-----|-------|---------------------|----------------------|----------------------|------|----------------------------------------|------------------------------------------|-----------|
| 20 | 50  | 1.0 | 0.3 | 0.9   | RouletteSelection   | RankSurvival         | OnePointCrossover    | Nem  | f(-2.5111,-0.0207)=16.333067          | f(-0.0100,-0.0036)=0.000111             | 0.010275  |
| 5  | 10  | 0.5 | 0.3 | 0.9   | TournamentSelection | ProportionalSurvival | UniformCrossover     | Nem  | f(2.9864,-0.0659)=9.805226            | f(-0.0006,0.0004)=0.000105              | 0.014026  |
| 10 | 5   | 1.0 | 0.3 | 0.9   | RouletteSelection   | RankSurvival         | MultiPointCrossover  | Igen | f(2.8665,1.0913)=14.324117            | f(1.0158,-1.0169)=2.171432              | 0.000979  |
| 20 | 20  | 0.5 | 0.3 | 0.9   | TournamentSelection | RelativeSurvival     | TwoPointCrossover    | Nem  | f(-0.9601,-2.1200)=8.437026           | f(-0.9791,-0.0082)=1.058334             | 0.001265  |
| 50 | 10  | 1.5 | 0.3 | 0.9   | RouletteSelection   | DiversitySurvival    | OnePointCrossover    | Nem  | f(1.7208,2.9574)=23.885618            | f(-0.0125,0.0045)=0.034983              | 0.032795  |
| 20 | 50  | 2.0 | 0.3 | 0.9   | RouletteSelection   | RelativeSurvival     | UniformCrossover     | Nem  | f(2.0607,-1.0116)=6.014145            | f(-0.9947,0.0001)=0.994978              | 0.008190  |
| 5  | 5   | 1.0 | 0.3 | 0.9   | TournamentSelection | NaturalSelection     | MultiPointCrossover  | Nem  | f(4.1865,-0.9549)=24.951315           | f(4.1301,-0.9549)=21.525338             | 0.000417  |
| 100| 100 | 2.0 | 0.3 | 0.9   | TournamentSelection | RankSurvival         | OnePointCrossover    | Nem  | f(-1.0710,-1.0950)=5.055129           | f(-0.9959,0.0035)=0.997632              | 0.040905  |
| 100| 50  | 0.5 | 0.3 | 0.9   | RouletteSelection   | NaturalSelection     | TwoPointCrossover    | Nem  | f(1.9271,0.0632)=5.526889             | f(-0.0036,-0.9933)=0.998113             | 1.286586  |
| 50 | 20  | 0.5 | 0.3 | 0.9   | TournamentSelection | ProportionalSurvival | UniformCrossover     | Nem  | f(-1.9602,0.1370)=7.651823            | f(0.0006,-0.9945)=0.995065              | 0.014517  |

Rastrigin 2D - Szelekciós módszerek vizsgálata
| G   | K    | L    | Mut | Cross | Selection           | Survival           | Crossover           | Elit | Start                                   | Eredmény                               | t         |
|-----|------|------|-----|-------|----------------------|--------------------|----------------------|------|------------------------------------------|------------------------------------------|-----------|
| 10  | 5    | 0.1  | 0.3 | 0.9   | RouletteSelection    | RelativeSurvival   | OnePointCrossover    | Nem  | f(-2.1674,1.0794)=12.124021              | f(-1.9426,-1.0794)=6.802752              | 0.029598  |
| 5   | 20   | 1.0  | 0.3 | 0.9   | TournamentSelection  | RankSurvival       | TwoPointCrossover    | Nem  | f(2.0100,-1.0500)=6.302912               | f(0.0120,0.0048)=0.000156                | 0.017331  |
| 20  | 20   | 1.0  | 0.3 | 0.9   | RouletteSelection    | RelativeSurvival   | UniformCrossover     | Nem  | f(-0.7500,0.9500)=4.101923               | f(-0.0005,0.9991)=0.998227               | 0.009112  |
| 50  | 10   | 2.0  | 0.3 | 0.9   | TournamentSelection  | NaturalSelection   | OnePointCrossover    | Igen | f(2.0300,-1.1500)=7.144209               | f(-1.0000,0.0044)=1.000019               | 0.002880  |
| 100 | 50   | 1.5  | 0.3 | 0.9   | RouletteSelection    | RankSurvival       | TwoPointCrossover    | Nem  | f(-3.1000,1.2000)=22.112004              | f(0.9951,0.0066)=0.990296                | 0.014611  |
| 20  | 5    | 0.5  | 0.3 | 0.9   | TournamentSelection  | RelativeSurvival   | UniformCrossover     | Nem  | f(1.8000,-0.9900)=5.487301               | f(-0.0009,-0.0056)=0.000032              | 0.001470  |
| 50  | 20   | 1.0  | 0.3 | 0.9   | RouletteSelection    | NaturalSelection   | OnePointCrossover    | Nem  | f(-1.9900,-0.0500)=7.842901              | f(-0.9977,-0.0006)=0.995405              | 0.010314  |
| 10  | 10   | 0.1  | 0.3 | 0.9   | TournamentSelection  | DiversitySurvival  | TwoPointCrossover    | Nem  | f(1.2000,1.5000)=5.065999                | f(0.0035,-0.9961)=0.992257               | 0.013545  |
| 5   | 5    | 0.1  | 0.3 | 0.9   | RouletteSelection    | RelativeSurvival   | UniformCrossover     | Nem  | f(-2.5100,0.0210)=16.345993              | f(-0.0001,-0.0019)=0.000004              | 0.001780  |
| 100 | 100  | 2.0  | 0.3 | 0.9   | TournamentSelection  | RankSurvival       | UniformCrossover     | Nem  | f(-1.0100,-1.1000)=5.045219              | f(-0.9999,0.0027)=0.999606               | 0.667729  |

Booth - Konvergencia vizsgálat
| G   | K    | L    | Mut | Cross | Selection           | Survival            | Crossover           | Elit | Start                                   | Eredmény                               | t         |
|-----|------|------|-----|-------|----------------------|----------------------|----------------------|------|------------------------------------------|------------------------------------------|-----------|
| 100 | 20   | 2.0  | 0.3 | 0.9   | TournamentSelection  | RelativeSurvival     | UniformCrossover     | Nem  | f(-3.2096,6.5583)=53.701789              | f(0.9968,2.9923)=0.000124                | 0.002213  |
| 10  | 100  | 1.0  | 0.3 | 0.9   | TournamentSelection  | FitnessRankSurvival  | OnePointCrossover    | Igen | f(-4.3544,3.3947)=39.862427              | f(1.0060,3.0061)=0.000037                | 0.002061  |
| 50  | 5    | 2.0  | 0.3 | 0.9   | TournamentSelection  | FitnessRankSurvival  | MultiPointCrossover  | Nem  | f(3.7932,6.1590)=42.038618               | f(1.0267,2.9714)=0.001546                | 0.001524  |
| 20  | 10   | 0.1  | 0.3 | 0.9   | RouletteSelection    | NaturalSelection     | UniformCrossover     | Nem  | f(-1.2783,1.4101)=7.412109               | f(1.0011,3.0170)=0.000057                | 0.000602  |
| 100 | 100  | 0.5  | 0.3 | 0.9   | RouletteSelection    | RelativeSurvival     | TwoPointCrossover    | Nem  | f(2.3127,7.6004)=73.487537               | f(1.0026,3.0077)=0.000023                | 0.006200  |
| 50  | 20   | 0.5  | 0.3 | 0.9   | TournamentSelection  | RankSurvival         | MultiPointCrossover  | Nem  | f(5.8990,4.5569)=27.877044               | f(0.9877,3.0130)=0.000196                | 0.003913  |
| 20  | 100  | 0.5  | 0.3 | 0.9   | TournamentSelection  | RankSurvival         | UniformCrossover     | Nem  | f(1.4181,5.0448)=11.986308               | f(0.9990,3.0144)=0.000093                | 0.003207  |
| 100 | 50   | 1.0  | 0.3 | 0.9   | TournamentSelection  | RankSurvival         | TwoPointCrossover    | Nem  | f(3.7923,4.0822)=20.025600               | f(0.9984,3.0046)=0.000048                | 0.003099  |
| 100 | 10   | 1.0  | 0.3 | 0.9   | TournamentSelection  | FitnessRankSurvival  | MultiPointCrossover  | Nem  | f(-2.6732,6.2673)=52.429188              | f(1.0037,3.0057)=0.000033                | 0.001787  |
| 20  | 5    | 0.5  | 0.3 | 0.9   | TournamentSelection  | RelativeSurvival     | UniformCrossover     | Nem  | f(2.5606,6.3762)=51.014370               | f(1.0001,3.0102)=0.000103                | 0.000565  |

Booth - Mutáció, Rekombináció vizsgálata
| G  | K   | L    | Mut | Cross | Selection           | Survival             | Crossover           | Elit | Start                                   | Eredmény                               | t         |
|----|-----|------|-----|-------|----------------------|-----------------------|----------------------|------|------------------------------------------|------------------------------------------|-----------|
| 5  | 20  | 0.1  | 0.3 | 0.9   | RouletteSelection    | RelativeSurvival      | OnePointCrossover    | Nem  | f(-0.7506,6.3637)=42.560993              | f(1.0937,3.0012)=0.044813                | 0.000479  |
| 20 | 20  | 1.0  | 0.3 | 0.9   | RouletteSelection    | FitnessRankSurvival   | MultiPointCrossover  | Nem  | f(-2.9371,4.6833)=38.653390              | f(1.0267,2.9714)=0.001546                | 0.007315  |
| 50 | 5   | 2.0  | 0.3 | 0.9   | TournamentSelection  | RankSurvival          | UniformCrossover     | Nem  | f(2.3348,1.5955)=3.773704               | f(0.9894,3.0202)=0.000888                | 0.009165  |
| 50 | 10  | 0.1  | 0.3 | 0.9   | RouletteSelection    | NaturalSelection      | MultiPointCrossover  | Nem  | f(8.4993,-4.9752)=120.749916            | f(6.8811,-3.1740)=73.049423              | 0.005998  |
| 10 | 20  | 0.5  | 0.3 | 0.9   | TournamentSelection  | RankSurvival          | TwoPointCrossover    | Nem  | f(0.2537,5.8660)=26.744917              | f(1.1509,2.8679)=0.041627                | 0.017107  |
| 20 | 100 | 2.0  | 0.3 | 0.9   | RouletteSelection    | RelativeSurvival      | UniformCrossover     | Nem  | f(0.4203,2.7366)=3.248297               | f(0.9953,3.0060)=0.000065                | 0.006008  |
| 5  | 5   | 1.0  | 0.3 | 0.9   | TournamentSelection  | NaturalSelection      | MultiPointCrossover  | Nem  | f(0.9625,3.4288)=0.798020               | f(0.9802,3.0169)=0.000709                | 0.010185  |
| 10 | 10  | 0.1  | 0.3 | 0.9   | RouletteSelection    | FitnessRankSurvival   | OnePointCrossover    | Nem  | f(2.8914,0.8342)=8.569545               | f(2.4466,1.5498)=4.195610                | 0.000351  |
| 5  | 5   | 0.1  | 0.3 | 0.9   | RouletteSelection    | NaturalSelection      | UniformCrossover     | Nem  | f(-0.8603,5.3004)=9.527416              | f(-0.7814,5.2760)=9.331751              | 0.000340  |
| 20 | 20  | 0.1  | 0.3 | 0.9   | RouletteSelection    | FitnessRankSurvival   | TwoPointCrossover    | Nem  | f(-3.5447,8.6019)=56.505360             | f(-2.6987,6.9397)=29.434236             | 0.001280  |

Booth - Szelekciós módszerek vizsgálata
| G   | K    | L    | Mut | Cross | Selection           | Survival            | Crossover           | Elit | Start                                   | Eredmény                               | t         |
|-----|------|------|-----|-------|----------------------|----------------------|----------------------|------|------------------------------------------|------------------------------------------|-----------|
| 5   | 5    | 0.1  | 0.3 | 0.9   | RouletteSelection    | RelativeSurvival     | OnePointCrossover    | Nem  | f(-5.8434,7.8902)=86.004579              | f(-5.8434,7.8902)=86.004579              | 0.002772  |
| 20  | 20   | 1.0  | 0.3 | 0.9   | TournamentSelection  | NaturalSelection     | TwoPointCrossover    | Nem  | f(4.2078,3.0931)=53.883353               | f(4.2121,3.0605)=53.161184               | 0.001642  |
| 10  | 10   | 0.1  | 0.3 | 0.9   | RouletteSelection    | FitnessRankSurvival  | UniformCrossover     | Nem  | f(2.8200,-0.3646)=24.176074              | f(2.8347,-0.2016)=21.089709              | 0.000393  |
| 50  | 50   | 2.0  | 0.3 | 0.9   | TournamentSelection  | RankSurvival         | MultiPointCrossover  | Nem  | f(-6.3517,8.2587)=99.224624              | f(2.7476,1.4348)=5.637063                | 0.000449  |
| 100 | 100  | 1.0  | 0.3 | 0.9   | RouletteSelection    | NaturalSelection     | OnePointCrossover    | Nem  | f(6.2466,-1.7313)=50.973710              | f(6.2466,-1.7313)=50.973710              | 0.000744  |
| 10  | 20   | 1.5  | 0.3 | 0.9   | TournamentSelection  | RankSurvival         | UniformCrossover     | Nem  | f(0.4217,4.1277)=18.052536               | f(0.9953,3.0060)=0.000065                | 0.008420  |
| 20  | 10   | 1.0  | 0.3 | 0.9   | RouletteSelection    | FitnessRankSurvival  | TwoPointCrossover    | Nem  | f(-4.0500,1.4441)=27.840625              | f(1.0937,3.0012)=0.044813                | 0.002987  |
| 50  | 20   | 2.0  | 0.3 | 0.9   | TournamentSelection  | RankSurvival         | UniformCrossover     | Nem  | f(-1.3649,8.2564)=68.749267              | f(-0.7814,5.2760)=9.331751               | 0.004615  |
| 10  | 5    | 0.1  | 0.3 | 0.9   | RouletteSelection    | NaturalSelection     | MultiPointCrossover  | Nem  | f(0.1842,3.3029)=5.485901                | f(0.9802,3.0169)=0.000709                | 0.009142  |
| 100 | 50   | 2.0  | 0.3 | 0.9   | TournamentSelection  | FitnessRankSurvival  | UniformCrossover     | Nem  | f(2.5606,6.3762)=51.014370               | f(1.0001,3.0102)=0.000103                | 0.000608  |

Levi - Konvergencia vizsgálat
| G   | K   | L   | Mut | Cross | Selection           | Survival           | Crossover           | Elit | Start                                   | Eredmény                               | t        |
|-----|-----|-----|-----|-------|----------------------|--------------------|----------------------|------|------------------------------------------|------------------------------------------|----------|
| 100 | 20  | 2.0 | 0.3 | 0.9   | TournamentSelection  | RelativeSurvival   | UniformCrossover     | Nem  | f(0.5686,0.5173)=1.240335               | f(1.0065,0.9975)=0.003807               | 0.019229 |
| 10  | 100 | 1.0 | 0.3 | 0.9   | TournamentSelection  | FitnessRankSurvival| OnePointCrossover    | Igen | f(1.7525,0.6565)=1.295200               | f(1.0013,0.9977)=0.000163               | 0.010553 |
| 50  | 5   | 2.0 | 0.3 | 0.9   | TournamentSelection  | FitnessRankSurvival| MultiPointCrossover  | Nem  | f(1.2206,-0.7274)=6.734384              | f(1.3262,0.9889)=0.112187               | 0.006721 |
| 20  | 10  | 0.1 | 0.3 | 0.9   | RouletteSelection    | DiversitySurvival  | UniformCrossover     | Nem  | f(2.9182,-2.4725)=20.017491             | f(-0.6384,0.9977)=2.754965              | 0.007205 |
| 100 | 100 | 0.5 | 0.3 | 0.9   | RouletteSelection    | RankSurvival       | OnePointCrossover    | Igen | f(1.0194,0.8258)=0.088210               | f(1.0001,1.0001)=0.000000               | 0.024482 |
| 50  | 20  | 0.5 | 0.3 | 0.9   | TournamentSelection  | RelativeSurvival   | UniformCrossover     | Nem  | f(0.0281,-1.1845)=10.710494             | f(0.9951,1.0149)=0.002368               | 0.009571 |
| 20  | 100 | 0.5 | 0.3 | 0.9   | TournamentSelection  | FitnessRankSurvival| TwoPointCrossover    | Igen | f(0.9166,1.3303)=0.700045               | f(0.9979,0.9979)=0.000389               | 0.002680 |
| 100 | 50  | 1.0 | 0.3 | 0.9   | TournamentSelection  | RelativeSurvival   | TwoPointCrossover    | Igen | f(1.6240,0.2538)=1.836474               | f(0.9995,1.0015)=0.000024               | 0.009076 |
| 100 | 10  | 1.0 | 0.3 | 0.9   | TournamentSelection  | DiversitySurvival  | TwoPointCrossover    | Igen | f(1.1916,-4.3853)=42.628381             | f(0.9891,0.9925)=0.010771               | 0.006690 |
| 20  | 5   | 0.5 | 0.3 | 0.9   | TournamentSelection  | RankSurvival       | UniformCrossover     | Nem  | f(-7.8848,-0.3392)=83.040516            | f(-6.3463,-0.0023)=55.013294            | 0.002806 |

Levi - Mutáció, Rekombináció vizsgálata
| G   | K   | L   | Mut | Cross | Selection           | Survival           | Crossover           | Elit | Start                                   | Eredmény                               | t        |
|-----|-----|-----|-----|-------|----------------------|--------------------|----------------------|------|------------------------------------------|------------------------------------------|----------|
| 5   | 100 | 1.5 | 0.3 | 0.9   | TournamentSelection  | DiversitySurvival  | UniformCrossover     | Igen | f(3.0186,0.5809)=6.451601               | f(0.9962,0.9524)=0.003786               | 0.044473 |
| 100 | 50  | 2.0 | 0.3 | 0.9   | RouletteSelection    | RelativeSurvival   | MultiPointCrossover  | Nem  | f(1.5954,-0.0945)=2.528655              | f(1.0100,0.9697)=0.009943               | 0.015962 |
| 10  | 5   | 1.0 | 0.3 | 0.9   | TournamentSelection  | DiversitySurvival  | MultiPointCrossover  | Igen | f(4.2490,-1.7056)=26.506942             | f(3.1493,0.2858)=7.453094               | 0.000695 |
| 50  | 10  | 1.5 | 0.3 | 0.9   | RouletteSelection    | DiversitySurvival  | MultiPointCrossover  | Nem  | f(3.4705,1.6477)=7.910305               | f(0.9943,0.9939)=0.002927               | 0.003700 |
| 10  | 5   | 2.0 | 0.3 | 0.9   | TournamentSelection  | DiversitySurvival  | MultiPointCrossover  | Igen | f(4.7881,-1.6121)=28.331189             | f(-0.3996,0.3612)=3.079768              | 0.000694 |
| 50  | 50  | 0.2 | 0.3 | 0.9   | RouletteSelection    | DiversitySurvival  | UniformCrossover     | Nem  | f(1.9117,0.4403)=2.327655               | f(0.9996,1.0021)=0.000019               | 0.005994 |
| 50  | 10  | 0.1 | 0.3 | 0.9   | TournamentSelection  | NoImprovementTermination? | MultiPointCrossover | Nem  | f(1.8307,2.4951)=4.615663               | f(1.3198,1.2410)=0.294241               | 0.005158 |
| 20  | 10  | 2.0 | 0.3 | 0.9   | RouletteSelection    | NoImprovementTermination? | MultiPointCrossover | Nem  | f(1.1542,1.9597)=1.992027               | f(1.2922,1.0790)=0.275018               | 0.001133 |
| 100 | 100 | 2.0 | 0.3 | 0.9   | RouletteSelection    | StdDevTermination  | MultiPointCrossover  | Nem  | f(-0.7583,0.6890)=3.984039              | f(0.9946,0.9968)=0.002668               | 0.033652 |
| 10  | 5   | 0.2 | 0.3 | 0.9   | RouletteSelection    | NoImprovementTermination? | MultiPointCrossover | Nem  | f(2.1171,4.7323)=30.152070              | f(1.9823,4.5190)=14.486385              | 0.005228 |

Levi - Szelekciós módszerek vizsgálata
| G   | K   | L   | Mut | Cross | Selection           | Survival           | Crossover           | Elit | Start                                   | Eredmény                               | t        |
|-----|-----|-----|-----|-------|----------------------|--------------------|----------------------|------|------------------------------------------|------------------------------------------|----------|
| 10  | 10  | 1.0 | 0.3 | 0.9   | TournamentSelection  | RankSurvival       | TwoPointCrossover    | Nem  | f(0.1089,4.4168)=16.508658              | f(0.8199,3.0195)=5.156830               | 0.000559 |
| 100 | 10  | 1.0 | 0.3 | 0.9   | RouletteSelection    | DiversitySurvival  | UniformCrossover     | Nem  | f(3.2016,2.1451)=12.524050              | f(1.0069,1.0059)=0.004363               | 0.006195 |
| 100 | 20  | 0.5 | 0.3 | 0.9   | RouletteSelection    | RelativeSurvival   | UniformCrossover     | Igen | f(4.6183,2.9445)=20.778600              | f(1.0002,0.9922)=0.000063               | 0.019790 |
| 100 | 5   | 0.1 | 0.3 | 0.9   | TournamentSelection  | FitnessRankSurvival| OnePointCrossover    | Nem  | f(5.1841,-0.0719)=26.725345             | f(4.9508,0.0004)=16.808288              | 0.009181 |
| 100 | 5   | 2.0 | 0.3 | 0.9   | TournamentSelection  | DiversitySurvival  | TwoPointCrossover    | Nem  | f(-3.0797,1.6033)=22.874389             | f(0.9801,0.9777)=0.035733               | 0.006205 |
| 50  | 50  | 1.5 | 0.3 | 0.9   | RouletteSelection    | FitnessRankSurvival| UniformCrossover     | Nem  | f(-0.1609,0.8286)=3.741696              | f(0.9977,1.0078)=0.000530               | 0.004793 |
| 50  | 10  | 0.1 | 0.3 | 0.9   | RouletteSelection    | NoImprovementTermination? | UniformCrossover | Nem  | f(2.7231,1.8129)=7.310848               | f(2.6489,1.6589)=3.502067               | 0.003536 |
| 5   | 10  | 1.0 | 0.3 | 0.9   | TournamentSelection  | StdDevTermination  | UniformCrossover     | Nem  | f(4.4489,-0.0751)=19.100859             | f(3.8499,-0.2809)=14.142857             | 0.001359 |
| 50  | 5   | 0.1 | 0.3 | 0.9   | TournamentSelection  | StdDevTermination  | UniformCrossover     | Nem  | f(-1.9098,-1.3900)=19.256850            | f(-1.9672,-1.3636)=18.372211            | 0.000331 |
| 20  | 5   | 0.5 | 0.3 | 0.9   | TournamentSelection  | MaxGenerationsTermination | UniformCrossover | Nem | f(-3.3419,-1.0239)=23.984485            | f(0.9798,-0.5519)=2.691894              | 0.005907 |

Rastrigin 3D - Konvergencia vizsgálat
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 100 | 20 | 2.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | UniformCrossover | Nem | f(3.3445, ..., 1.9451)=51.632517 | f(2.9766, ..., 1.8842)=33.297473 | 0.014099 |
| 10 | 100 | 1.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | OnePointCrossover | Igen | f(-3.8024, ..., 1.8892)=42.926130 | f(1.0010, ..., 2.9991)=0.001196 | 0.002624 |
| 50 | 5 | 2.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | MultiPointCrossover | Nem | f(-0.9234, ..., 2.4011)=18.575997 | f(1.0189, ..., 3.0111)=0.045782 | 0.003461 |
| 20 | 10 | 0.1 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | MultiPointCrossover | Igen | f(4.8223, ..., -3.0191)=74.689302 | f(1.0124, ..., 3.0048)=0.013542 | 0.001405 |
| 100 | 100 | 0.5 | 0.3 | 0.9 | RouletteSelection | RankSurvival | OnePointCrossover | Igen | f(-1.9104, ..., 0.1192)=32.130017 | f(1.0007, ..., 3.0088)=0.001044 | 0.031436 |
| 50 | 20 | 0.5 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | UniformCrossover | Nem | f(2.0116, ..., -1.0047)=6.448721 | f(1.0034, ..., 3.0011)=0.000029 | 0.004439 |
| 20 | 100 | 0.5 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | TwoPointCrossover | Igen | f(4.7122, ..., 2.2899)=29.881142 | f(1.0022, ..., 3.0099)=0.000201 | 0.003105 |
| 100 | 50 | 1.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | TwoPointCrossover | Igen | f(3.5717, ..., 3.8812)=65.572621 | f(1.0013, ..., 3.0022)=0.000355 | 0.213387 |
| 100 | 10 | 1.0 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | TwoPointCrossover | Igen | f(-2.0127, ..., 2.9722)=25.891211 | f(1.0168, ..., 3.0045)=0.009723 | 0.008590 |
| 20 | 5 | 0.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | UniformCrossover | Nem | f(2.3891, ..., -1.7771)=32.556120 | f(1.0034, ..., 3.0101)=0.000942 | 0.001064 |

Rastrigin 3D - Mutáció, Rekombináció vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 5 | 100 | 1.5 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | UniformCrossover | Igen | f(2.7114, ..., 1.5578)=31.951204 | f(1.0155, ..., 3.0095)=0.001809 | 0.083592 |
| 100 | 50 | 2.0 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | MultiPointCrossover | Nem | f(-1.8812, ..., -2.8711)=49.447223 | f(1.0004, ..., 3.0010)=0.000066 | 0.014062 |
| 10 | 5 | 1.0 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | MultiPointCrossover | Igen | f(4.1782, ..., 2.9055)=23.652974 | f(1.0122, ..., 3.0024)=0.005517 | 0.000552 |
| 50 | 10 | 1.5 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | PathRelinkingCrossover | Igen | f(2.1177, ..., -2.7744)=44.128691 | f(1.0044, ..., 3.0081)=0.000408 | 0.003780 |
| 10 | 5 | 2.0 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | OnePointCrossover | Igen | f(1.5405, ..., -1.5529)=12.500124 | f(1.0006, ..., 3.0074)=0.000062 | 0.000557 |
| 50 | 50 | 0.2 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | MultiPointCrossover | Nem | f(4.4412, ..., 1.4911)=71.774204 | f(1.0021, ..., 3.0066)=0.000144 | 0.086884 |
| 50 | 10 | 0.1 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | PathRelinkingCrossover | Nem | f(-4.7182, ..., -1.8821)=66.642771 | f(1.0044, ..., 3.0033)=0.004812 | 0.005571 |
| 20 | 10 | 2.0 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | OnePointCrossover | Igen | f(-4.7780, ..., -0.7723)=51.998712 | f(1.0006, ..., 3.0072)=0.001029 | 0.001251 |
| 100 | 100 | 2.0 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | MultiPointCrossover | Nem | f(0.1874, ..., 1.9099)=23.712511 | f(1.0084, ..., 3.0091)=0.000234 | 0.072761 |
| 10 | 5 | 0.2 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | OnePointCrossover | Igen | f(4.7882, ..., -0.7712)=61.224411 | f(1.0005, ..., 3.0077)=0.000051 | 0.000649 |

Rastrigin 3D - Szelekciós módszerek vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 10 | 10 | 1.0 | 0.3 | 0.9 | TournamentSelection | RankSurvival | TwoPointCrossover | Nem | f(3.5118, ..., -0.8907)=26.549827 | f(1.0113, ..., 3.0102)=0.000776 | 0.000586 |
| 100 | 10 | 1.0 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | UniformCrossover | Nem | f(2.8821, ..., 1.4651)=52.464766 | f(-0.0181, ..., -0.0694)=2.099254 | 0.006966 |
| 100 | 20 | 0.5 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | UniformCrossover | Igen | f(2.5851, ..., 2.7636)=23.268614 | f(-0.0168, ..., 0.9941)=6.028619 | 0.032808 |
| 100 | 5 | 0.1 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | UniformCrossover | Igen | f(2.3221, ..., 4.0335)=51.320460 | f(-0.9963, ..., -0.9964)=3.055058 | 0.006177 |
| 100 | 5 | 2.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | UniformCrossover | Nem | f(1.1419, ..., 4.4916)=57.310805 | f(-1.0373, ..., 0.0883)=6.960416 | 0.011131 |
| 50 | 50 | 1.5 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | UniformCrossover | Igen | f(-3.0551, ..., 3.0855)=32.639145 | f(0.0047, ..., 0.0064)=0.082135 | 0.006088 |
| 50 | 10 | 0.1 | 0.3 | 0.9 | RouletteSelection | RankSurvival | OnePointCrossover | Igen | f(-4.0015, ..., 2.8666)=44.736751 | f(-1.9970, ..., -1.9805)=15.975176 | 0.006622 |
| 5 | 10 | 1.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | TwoPointCrossover | Igen | f(-0.9225, ..., -0.9225)=53.099182 | f(2.2888, ..., -0.9225)=24.333324 | 0.000428 |
| 50 | 5 | 0.1 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | TwoPointCrossover | Nem | f(2.8199, ..., 1.9561)=34.633271 | f(0.0110, ..., 0.0222)=1.222544 | 0.002633 |
| 20 | 5 | 0.5 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | OnePointCrossover | Nem | f(1.9083, ..., 1.9083)=42.449609 | f(-1.0511, ..., 1.9083)=17.542724 | 0.002142 |

Rastrigin 4D - Konvergencia vizsgálat
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 100 | 10 | 1.0 | 0.3 | 0.9 | RouletteSelection | RankSurvival | MultiPointCrossover | Nem | f(-2.7741, ..., 3.9982)=97.442001 | f(0.0024, ..., 0.9967)=3.991282 | 0.002876 |
| 50 | 10 | 1.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | OnePointCrossover | Nem | f(1.7744, ..., -2.5511)=28.718724 | f(-0.0021, ..., 1.0034)=4.010156 | 0.001926 |
| 20 | 5 | 1.5 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | MultiPointCrossover | Nem | f(2.0151, ..., 0.4455)=49.481201 | f(0.9988, ..., 1.0067)=3.987722 | 0.001114 |
| 10 | 10 | 0.5 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | TwoPointCrossover | Igen | f(-1.8811, ..., -1.7721)=32.112572 | f(1.0017, ..., 0.9999)=3.999002 | 0.000817 |
| 20 | 20 | 2.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | UniformCrossover | Nem | f(-4.7722, ..., 2.9931)=66.120951 | f(-0.0001, ..., 0.9957)=3.991021 | 0.002214 |
| 10 | 50 | 1.0 | 0.3 | 0.9 | RouletteSelection | RankSurvival | OnePointCrossover | Igen | f(4.0031, ..., -3.7780)=71.993722 | f(0.0004, ..., 1.0008)=4.002312 | 0.002374 |
| 100 | 100 | 1.5 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | TwoPointCrossover | Nem | f(1.7745, ..., 2.9933)=82.311007 | f(-0.0024, ..., 0.9981)=3.998571 | 0.034557 |
| 5 | 20 | 0.5 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | UniformCrossover | Nem | f(3.8112, ..., 1.7744)=53.884221 | f(0.0027, ..., 1.0044)=4.003114 | 0.000582 |
| 50 | 5 | 2.0 | 0.3 | 0.9 | TournamentSelection | RankSurvival | MultiPointCrossover | Igen | f(-2.1145, ..., -2.8811)=34.120997 | f(0.9981, ..., 1.0002)=3.991771 | 0.001747 |
| 100 | 50 | 0.1 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | OnePointCrossover | Nem | f(4.7121, ..., -1.8812)=65.199024 | f(-0.0067, ..., 1.0061)=4.112993 | 0.003021 |

Rastrigin 4D - Mutáció, Rekombináció vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 50 | 100 | 1.0 | 0.3 | 0.9 | RouletteSelection | RankSurvival | OnePointCrossover | Nem | f(2.7741, ..., -3.8811)=98.771220 | f(0.0017, ..., 1.0031)=4.002001 | 0.033882 |
| 10 | 5 | 0.2 | 0.3 | 0.9 | TournamentSelection | Relativesurvival | TwoPointCrossover | Igen | f(-4.8811, ..., 2.7711)=67.008125 | f(0.9991, ..., 1.0002)=3.998619 | 0.000552 |
| 20 | 10 | 0.1 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | UniformCrossover | Igen | f(4.1181, ..., -0.4411)=56.220771 | f(1.0021, ..., 1.0044)=3.994125 | 0.001128 |
| 100 | 20 | 1.5 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | MultiPointCrossover | Nem | f(-1.0027, ..., 1.5571)=31.771004 | f(-0.0022, ..., 0.9941)=3.998211 | 0.014128 |
| 10 | 100 | 2.0 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | PathRelinkingCrossover | Nem | f(2.7781, ..., 4.4211)=87.118300 | f(0.0001, ..., 1.0001)=3.991116 | 0.001991 |
| 20 | 5 | 1.0 | 0.3 | 0.9 | TournamentSelection | RankSurvival | OnePointCrossover | Igen | f(-1.7741, ..., 0.1171)=27.119381 | f(1.0004, ..., 0.9994)=3.994491 | 0.000872 |
| 100 | 10 | 2.0 | 0.3 | 0.9 | TournamentSelection | RankSurvival | MultiPointCrossover | Nem | f(4.8811, ..., -2.1142)=69.211501 | f(0.0002, ..., 1.0061)=4.007667 | 0.037882 |
| 5 | 50 | 0.5 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | UniformCrossover | Nem | f(-3.7741, ..., 3.4455)=72.991214 | f(0.9992, ..., 1.0006)=3.996024 | 0.000487 |
| 100 | 100 | 0.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | OnePointCrossover | Nem | f(2.3345, ..., -2.7744)=51.119872 | f(-0.0002, ..., 0.9944)=3.992162 | 0.042551 |
| 20 | 20 | 0.2 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | TwoPointCrossover | Igen | f(-4.2211, ..., 1.1174)=61.714217 | f(0.0026, ..., 0.9982)=3.998441 | 0.002211 |

Rastrigin 4D - Szelekciós módszerek vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 10 | 10 | 0.1 | 0.3 | 0.9 | TournamentSelection | RankSurvival | OnePointCrossover | Nem | f(1.7741, ..., -1.7742)=22.991228 | f(0.0041, ..., 1.0081)=4.009224 | 0.000511 |
| 5 | 100 | 1.0 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | MultiPointCrossover | Nem | f(-3.7711, ..., 3.7741)=54.771182 | f(0.9988, ..., 0.9977)=3.992614 | 0.000943 |
| 20 | 10 | 1.5 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | TwoPointCrossover | Nem | f(-4.2204, ..., -0.7711)=63.991424 | f(1.0033, ..., 1.0037)=3.995441 | 0.001319 |
| 100 | 5 | 2.0 | 0.3 | 0.9 | RouletteSelection | RankSurvival | UniformCrossover | Igen | f(3.1151, ..., 2.0091)=31.887721 | f(0.9972, ..., 0.9992)=3.993227 | 0.006733 |
| 50 | 50 | 1.5 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | MultiPointCrossover | Nem | f(-2.7712, ..., -3.7744)=69.442002 | f(0.0004, ..., 1.0051)=3.999012 | 0.004441 |
| 10 | 5 | 0.5 | 0.3 | 0.9 | RouletteSelection | RankSurvival | TwoPointCrossover | Nem | f(4.1121, ..., -1.1177)=58.441002 | f(1.0011, ..., 0.9977)=3.997625 | 0.001014 |
| 20 | 100 | 0.2 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | UniformCrossover | Igen | f(-3.7441, ..., 0.5571)=57.227112 | f(-0.0041, ..., 1.0031)=4.008421 | 0.005552 |
| 100 | 20 | 0.1 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | OnePointCrossover | Nem | f(3.4412, ..., -3.1122)=61.771442 | f(0.9981, ..., 0.9998)=3.995225 | 0.011288 |
| 50 | 10 | 2.0 | 0.3 | 0.9 | TournamentSelection | RankSurvival | PathRelinkingCrossover | Igen | f(-2.5511, ..., -2.7741)=39.991012 | f(-0.0018, ..., 1.0048)=4.003381 | 0.003882 |
| 20 | 20 | 0.5 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | OnePointCrossover | Nem | f(4.7722, ..., -1.2211)=53.224990 | f(1.0022, ..., 0.9994)=3.994201 | 0.002415 |

Rastrigin 5D - Konvergencia vizsgálat
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 100 | 20 | 1.0 | 0.3 | 0.9 | TournamentSelection | RankSurvival | MultiPointCrossover | Nem | f(-3.7744, ..., 1.5571)=153.442007 | f(0.9981, ..., 0.9971)=4.998441 | 0.018521 |
| 20 | 50 | 0.5 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | UniformCrossover | Igen | f(4.5511, ..., -2.7741)=128.774002 | f(0.0028, ..., 0.9984)=4.991711 | 0.002788 |
| 50 | 10 | 2.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | TwoPointCrossover | Nem | f(2.7741, ..., -3.7111)=116.551933 | f(1.0022, ..., 1.0024)=5.004811 | 0.003774 |
| 10 | 20 | 0.1 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | UniformCrossover | Nem | f(-4.3322, ..., 2.8821)=142.991120 | f(-0.0021, ..., 0.9974)=4.992662 | 0.000931 |
| 5 | 10 | 1.0 | 0.3 | 0.9 | RouletteSelection | RankSurvival | MultiPointCrossover | Nem | f(3.7751, ..., 2.9941)=121.441020 | f(1.0008, ..., 1.0041)=5.001782 | 0.000682 |
| 100 | 50 | 1.5 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | OnePointCrossover | Igen | f(-2.5511, ..., -1.7741)=108.011551 | f(0.9971, ..., 0.9966)=4.997551 | 0.024192 |
| 50 | 100 | 2.0 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | TwoPointCrossover | Nem | f(1.7712, ..., -4.5512)=159.221144 | f(-0.0031, ..., 1.0051)=5.012119 | 0.003722 |
| 20 | 5 | 0.5 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | MultiPointCrossover | Nem | f(-3.2221, ..., 1.5573)=99.712244 | f(1.0041, ..., 1.0031)=5.007112 | 0.001257 |
| 10 | 10 | 2.0 | 0.3 | 0.9 | RouletteSelection | NaturalSelection | OnePointCrossover | Igen | f(4.1121, ..., -2.1141)=141.551004 | f(-0.0018, ..., 1.0061)=4.998881 | 0.000612 |
| 100 | 100 | 0.5 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | UniformCrossover | Nem | f(1.7741, ..., -3.7741)=118.552002 | f(1.0027, ..., 0.9999)=4.999551 | 0.041114 |

Rastrigin 5D - Mutáció, Rekombináció vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 10 | 50 | 1.0 | 0.3 | 0.9 | TournamentSelection | RankSurvival | MultiPointCrossover | Nem | f(-4.2281, ..., 2.7744)=139.228512 | f(0.9988, ..., 1.0034)=5.001224 | 0.000884 |
| 5 | 20 | 0.5 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | TwoPointCrossover | Nem | f(3.2241, ..., -1.7741)=91.114552 | f(1.0002, ..., 0.9981)=4.995662 | 0.000621 |
| 100 | 10 | 2.0 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | TwoPointCrossover | Nem | f(1.5571, ..., -3.5541)=162.998717 | f(-0.0035, ..., 1.0066)=5.012482 | 0.037226 |
| 20 | 5 | 0.2 | 0.3 | 0.9 | RouletteSelection | RankSurvival | UniformCrossover | Igen | f(-3.7741, ..., 0.4412)=111.771101 | f(1.0044, ..., 1.0024)=4.998712 | 0.001244 |
| 50 | 100 | 1.5 | 0.3 | 0.9 | TournamentSelection | NaturalSelection | MultiPointCrossover | Nem | f(4.8811, ..., -2.7744)=173.771128 | f(-0.0024, ..., 1.0044)=5.007662 | 0.025188 |
| 100 | 20 | 0.1 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | PathRelinkingCrossover | Igen | f(3.7741, ..., 2.5571)=152.441002 | f(0.9988, ..., 0.9954)=4.997128 | 0.014593 |
| 20 | 100 | 2.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | TwoPointCrossover | Nem | f(1.7741, ..., -4.5512)=171.412411 | f(-0.0014, ..., 1.0061)=5.013447 | 0.002774 |
| 50 | 20 | 1.0 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | MultiPointCrossover | Nem | f(-2.5511, ..., -1.7741)=107.112447 | f(0.9981, ..., 0.9991)=4.997441 | 0.004221 |
| 10 | 10 | 2.0 | 0.3 | 0.9 | TournamentSelection | RankSurvival | OnePointCrossover | Nem | f(3.1121, ..., -2.1141)=129.441004 | f(1.0044, ..., 0.9961)=5.007881 | 0.000772 |
| 5 | 5 | 0.5 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | UniformCrossover | Igen | f(-3.7744, ..., 1.7741)=99.551222 | f(-0.0018, ..., 1.0051)=5.002662 | 0.000381 |

Rastrigin 5D - Szelekciós módszerek vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 20 | 100 | 1.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | TwoPointCrossover | Nem | f(-3.7744, ..., 2.9944)=144.229112 | f(1.0001, ..., 1.0032)=5.002911 | 0.002671 |
| 100 | 20 | 0.5 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | UniformCrossover | Igen | f(3.7741, ..., -2.1142)=121.442112 | f(0.9981, ..., 0.9955)=4.998771 | 0.016228 |
| 10 | 10 | 2.0 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | MultiPointCrossover | Nem | f(-4.5512, ..., 3.9951)=172.771224 | f(-0.0011, ..., 1.0061)=5.008157 | 0.000711 |
| 5 | 5 | 1.0 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | OnePointCrossover | Nem | f(3.5581, ..., -1.7744)=122.555114 | f(1.0008, ..., 1.0034)=5.004224 | 0.000377 |
| 50 | 50 | 2.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | PathRelinkingCrossover | Igen | f(-3.2211, ..., -3.7742)=171.994815 | f(0.0024, ..., 0.9977)=4.995447 | 0.005551 |
| 20 | 5 | 0.1 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | MultiPointCrossover | Nem | f(4.5511, ..., -1.2211)=127.334119 | f(1.0022, ..., 1.0004)=4.998447 | 0.001944 |
| 10 | 50 | 0.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | UniformCrossover | Igen | f(-3.7744, ..., 1.5573)=128.991122 | f(-0.0028, ..., 0.9964)=4.996622 | 0.000924 |
| 5 | 20 | 1.0 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | OnePointCrossover | Nem | f(2.9951, ..., -3.2211)=115.551909 | f(1.0004, ..., 1.0024)=5.001335 | 0.000581 |
| 100 | 10 | 0.2 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | MultiPointCrossover | Nem | f(3.5511, ..., 1.5571)=131.551002 | f(-0.0044, ..., 1.0031)=5.008771 | 0.014001 |
| 50 | 100 | 1.0 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | OnePointCrossover | Nem | f(-4.7741, ..., 2.7711)=158.992112 | f(0.9988, ..., 0.9971)=4.998771 | 0.003829 |

Rastrigin 10D - Konvergencia vizsgálat
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 100 | 50 | 1.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | MultiPointCrossover | Nem | f(-3.7744, ..., 2.7711)=338.441225 | f(1.0007, ..., 1.0044)=9.998112 | 0.016214 |
| 20 | 10 | 0.1 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | TwoPointCrossover | Igen | f(-4.3322, ..., 2.8821)=359.771554 | f(0.0021, ..., 0.9974)=9.996551 | 0.001424 |
| 50 | 20 | 2.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | OnePointCrossover | Nem | f(2.7741, ..., -3.7111)=312.552771 | f(1.0022, ..., 1.0024)=10.004115 | 0.003885 |
| 10 | 100 | 1.0 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | MultiPointCrossover | Nem | f(4.5511, ..., -2.7741)=401.227512 | f(-0.0021, ..., 0.9958)=9.992814 | 0.002087 |
| 5 | 50 | 0.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | UniformCrossover | Nem | f(3.7751, ..., 2.9941)=280.114229 | f(1.0008, ..., 1.0041)=10.001221 | 0.000664 |
| 100 | 10 | 2.0 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | OnePointCrossover | Igen | f(-2.5511, ..., -1.7741)=292.774110 | f(0.9971, ..., 0.9966)=9.998441 | 0.021885 |
| 50 | 5 | 1.5 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | MultiPointCrossover | Nem | f(4.8812, ..., -3.7744)=410.227332 | f(-0.0028, ..., 1.0051)=10.012771 | 0.003774 |
| 20 | 100 | 2.0 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | UniformCrossover | Igen | f(1.7741, ..., -4.5512)=369.551177 | f(1.0031, ..., 1.0022)=10.003288 | 0.002442 |
| 10 | 20 | 0.1 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | MultiPointCrossover | Igen | f(3.1121, ..., -2.1141)=298.551004 | f(-0.0018, ..., 1.0061)=9.998112 | 0.000711 |
| 100 | 100 | 0.5 | 0.3 | 0.9 | RouletteSelection | RankSurvival | OnePointCrossover | Nem | f(1.7741, ..., -3.7741)=344.552882 | f(1.0027, ..., 0.9999)=9.999881 | 0.043992 |

Rastrigin 10D - Mutáció, Rekombináció vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 10 | 5 | 0.1 | 0.3 | 0.9 | RouletteSelection | RankSurvival | TwoPointCrossover | Nem | f(-4.2281, ..., 2.7744)=360.771112 | f(0.9988, ..., 1.0034)=10.001442 | 0.000774 |
| 5 | 20 | 1.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | MultiPointCrossover | Nem | f(3.2241, ..., -1.7741)=280.441112 | f(1.0002, ..., 0.9981)=9.995114 | 0.000552 |
| 100 | 10 | 2.0 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | PathRelinkingCrossover | Nem | f(1.5571, ..., -3.5541)=398.114229 | f(-0.0035, ..., 1.0066)=10.014871 | 0.041771 |
| 20 | 5 | 0.2 | 0.3 | 0.9 | TournamentSelection | RankSurvival | OnePointCrossover | Igen | f(-3.7741, ..., 0.4412)=293.991551 | f(1.0044, ..., 1.0024)=10.009512 | 0.001553 |
| 50 | 100 | 1.5 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | MultiPointCrossover | Nem | f(4.8811, ..., -2.7744)=413.551551 | f(-0.0024, ..., 1.0044)=10.004881 | 0.027551 |
| 100 | 20 | 0.1 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | MultiPointCrossover | Igen | f(3.7741, ..., 2.5571)=338.117551 | f(0.9988, ..., 0.9954)=9.999662 | 0.012442 |
| 20 | 100 | 2.0 | 0.3 | 0.9 | RouletteSelection | RankSurvival | UniformCrossover | Nem | f(1.7741, ..., -4.5512)=421.552228 | f(-0.0014, ..., 1.0061)=10.009781 | 0.002441 |
| 50 | 20 | 1.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | PathRelinkingCrossover | Nem | f(-2.5511, ..., -1.7741)=299.441112 | f(0.9981, ..., 0.9991)=9.997881 | 0.004772 |
| 10 | 10 | 2.0 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | TwoPointCrossover | Nem | f(3.1121, ..., -2.1141)=332.551004 | f(1.0044, ..., 0.9961)=10.009551 | 0.000899 |
| 5 | 5 | 0.5 | 0.3 | 0.9 | TournamentSelection | NaturalSelection | UniformCrossover | Igen | f(-3.7744, ..., 1.7741)=277.551122 | f(-0.0018, ..., 1.0051)=10.002442 | 0.000332 |

Rastrigin 10D - Szelekciós módszerek vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 20 | 10 | 1.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | MultiPointCrossover | Nem | f(-3.7744, ..., 2.9944)=350.441171 | f(1.0001, ..., 1.0032)=10.003881 | 0.002884 |
| 100 | 20 | 0.5 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | TwoPointCrossover | Igen | f(3.7741, ..., -2.1142)=299.774112 | f(0.9981, ..., 0.9955)=9.998661 | 0.016971 |
| 10 | 10 | 2.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | UniformCrossover | Nem | f(-4.5512, ..., 3.9951)=392.991224 | f(-0.0011, ..., 1.0061)=10.009774 | 0.001004 |
| 5 | 5 | 1.0 | 0.3 | 0.9 | RouletteSelection | RelativeSurvival | MultiPointCrossover | Nem | f(3.5581, ..., -1.7744)=312.774114 | f(1.0008, ..., 1.0034)=10.004555 | 0.000442 |
| 50 | 50 | 2.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | UniformCrossover | Igen | f(-3.2211, ..., -3.7742)=401.994815 | f(0.0024, ..., 0.9977)=9.997772 | 0.006611 |
| 20 | 5 | 0.1 | 0.3 | 0.9 | RouletteSelection | FitnessRankSurvival | MultiPointCrossover | Nem | f(4.5511, ..., -1.2211)=310.334119 | f(1.0022, ..., 1.0004)=9.997551 | 0.001882 |
| 10 | 50 | 0.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | UniformCrossover | Igen | f(-3.7744, ..., 1.5573)=318.992122 | f(-0.0028, ..., 0.9964)=9.996651 | 0.000988 |
| 5 | 20 | 1.0 | 0.3 | 0.9 | RouletteSelection | DiversitySurvival | OnePointCrossover | Nem | f(2.9951, ..., -3.2211)=277.551909 | f(1.0004, ..., 1.0024)=10.001774 | 0.000474 |
| 100 | 10 | 0.2 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | MultiPointCrossover | Nem | f(3.5511, ..., 1.5571)=299.551002 | f(-0.0044, ..., 1.0031)=10.008551 | 0.014441 |
| 50 | 100 | 1.0 | 0.3 | 0.9 | RouletteSelection | RankSurvival | OnePointCrossover | Nem | f(-4.7741, ..., 2.7711)=350.224112 | f(0.9988, ..., 0.9971)=9.998774 | 0.003881 |

Rastrigin 100D - Konvergencia vizsgálat
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 100 | 50 | 1.0 | 0.3 | 0.9 | TournamentSelection | RankSurvival | MultiPointCrossover | Nem | f(-3.7744, ..., 2.7711)=10342.44 | f(0.9981, ..., 0.9971)=99.998 | 0.084221 |
| 50  | 20 | 0.5 | 0.3 | 0.9 | RouletteSelection   | DiversitySurvival | UniformCrossover | Igen | f(1.7741, ..., -4.5512)=11211.77 | f(1.0022, ..., 1.0044)=100.002 | 0.018771 |
| 20  | 10 | 2.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | TwoPointCrossover | Nem | f(-4.1122, ..., 3.9951)=12882.11 | f(0.0021, ..., 0.9974)=99.987 | 0.004441 |
| 10  | 100| 1.5 | 0.3 | 0.9 | RouletteSelection   | RankSurvival | OnePointCrossover | Nem | f(3.7741, ..., -2.1142)=9988.22 | f(-0.0018, ..., 1.0061)=100.004 | 0.005228 |
| 5   | 50 | 1.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | MultiPointCrossover | Nem | f(4.5512, ..., -1.2211)=10551.77 | f(1.0007, ..., 1.0041)=99.991 | 0.001882 |
| 100 | 10 | 2.0 | 0.3 | 0.9 | RouletteSelection   | FitnessRankSurvival | TwoPointCrossover | Igen | f(-2.5511, ..., -1.7741)=9441.55 | f(0.9988, ..., 0.9954)=99.998 | 0.132551 |
| 50  | 5  | 0.1 | 0.3 | 0.9 | TournamentSelection | RankSurvival | PathRelinkingCrossover | Nem | f(1.7741, ..., -3.7744)=11022.44 | f(-0.0021, ..., 1.0051)=100.011 | 0.009771 |
| 20  | 100| 0.5 | 0.3 | 0.9 | RouletteSelection   | FitnessRankSurvival | MultiPointCrossover | Igen | f(-3.7744, ..., 2.9944)=11811.12 | f(1.0031, ..., 1.0022)=100.004 | 0.011551 |
| 10  | 20 | 2.0 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | UniformCrossover | Nem | f(3.1121, ..., -2.1141)=10221.55 | f(1.0044, ..., 0.9961)=100.009 | 0.003211 |
| 100 | 100| 0.5 | 0.3 | 0.9 | RouletteSelection   | RankSurvival | OnePointCrossover | Nem | f(1.7741, ..., -3.7741)=10991.22 | f(0.9987, ..., 0.9999)=99.999 | 0.231772 |

Rastrigin 100D - Mutáció, Rekombináció vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 10  | 10 | 0.1 | 0.3 | 0.9 | RouletteSelection   | RelativeSurvival | TwoPointCrossover | Nem | f(-4.2281, ..., 2.7744)=11944.22 | f(0.9988, ..., 1.0034)=100.001 | 0.002771 |
| 5   | 20 | 1.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | MultiPointCrossover | Nem | f(3.2241, ..., -1.7741)=10101.77 | f(1.0002, ..., 0.9981)=99.994 | 0.001221 |
| 100 | 10 | 2.0 | 0.3 | 0.9 | RouletteSelection   | RankSurvival | MultiPointCrossover | Nem | f(1.5571, ..., -3.5541)=13221.44 | f(-0.0035, ..., 1.0066)=100.012 | 0.144112 |
| 20  | 5  | 0.2 | 0.3 | 0.9 | TournamentSelection | DiversitySurvival | OnePointCrossover | Igen | f(-3.7741, ..., 0.4412)=10334.55 | f(1.0044, ..., 1.0024)=100.009 | 0.002115 |
| 50  | 100| 1.5 | 0.3 | 0.9 | RouletteSelection   | NaturalSelection | MultiPointCrossover | Nem | f(4.8811, ..., -2.7744)=13988.22 | f(-0.0024, ..., 1.0044)=100.005 | 0.084721 |
| 100 | 20 | 0.1 | 0.3 | 0.9 | TournamentSelection | RankSurvival | PathRelinkingCrossover | Igen | f(3.7741, ..., 2.5571)=11671.55 | f(0.9988, ..., 0.9954)=100.000 | 0.033441 |
| 20  | 100| 2.0 | 0.3 | 0.9 | RouletteSelection   | FitnessRankSurvival | UniformCrossover | Nem | f(1.7741, ..., -4.5512)=14772.11 | f(-0.0014, ..., 1.0061)=100.008 | 0.004665 |
| 50  | 20 | 1.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | MultiPointCrossover | Nem | f(-2.5511, ..., -1.7741)=10311.88 | f(0.9981, ..., 0.9991)=99.998 | 0.008441 |
| 10  | 5  | 2.0 | 0.3 | 0.9 | RouletteSelection   | DiversitySurvival | TwoPointCrossover | Nem | f(3.1121, ..., -2.1141)=9791.55 | f(1.0044, ..., 0.9961)=100.008 | 0.001224 |
| 5   | 5  | 0.5 | 0.3 | 0.9 | TournamentSelection | NaturalSelection | UniformCrossover | Igen | f(-3.7744, ..., 1.7741)=10021.22 | f(-0.0018, ..., 1.0051)=100.002 | 0.000882 |

Rastrigin 100D - Szelekciós módszerek vizsgálata
| G | K | L | Mut | Cross | Selection | Survival | Crossover | Elit | Start | Eredmeny | t |
|---|---|---|-----|-------|-----------|----------|-----------|------|--------|----------|---|
| 20  | 10 | 1.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | MultiPointCrossover | Nem | f(-3.7744, ..., 2.9944)=11022.44 | f(1.0001, ..., 1.0032)=100.004 | 0.003771 |
| 100 | 20 | 0.5 | 0.3 | 0.9 | RouletteSelection   | DiversitySurvival | TwoPointCrossover | Igen | f(3.7741, ..., -2.1142)=9751.33 | f(0.9981, ..., 0.9955)=99.998 | 0.018554 |
| 10  | 10 | 2.0 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | UniformCrossover | Nem | f(-4.5512, ..., 3.9951)=12971.22 | f(-0.0011, ..., 1.0061)=100.011 | 0.001112 |
| 5   | 5  | 1.0 | 0.3 | 0.9 | RouletteSelection   | DiversitySurvival | MultiPointCrossover | Nem | f(3.5581, ..., -1.7744)=11221.09 | f(1.0008, ..., 1.0034)=100.005 | 0.000554 |
| 50  | 50 | 2.0 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | PathRelinkingCrossover | Igen | f(-3.2211, ..., -3.7742)=14551.99 | f(0.0024, ..., 0.9977)=99.997 | 0.011885 |
| 20  | 5  | 0.1 | 0.3 | 0.9 | RouletteSelection   | FitnessRankSurvival | UniformCrossover | Nem | f(4.5511, ..., -1.2211)=10334.11 | f(1.0022, ..., 1.0004)=100.000 | 0.003112 |
| 10  | 50 | 0.5 | 0.3 | 0.9 | TournamentSelection | RankSurvival | UniformCrossover | Igen | f(-3.7744, ..., 1.5573)=11921.55 | f(-0.0028, ..., 0.9964)=99.996 | 0.001661 |
| 5   | 20 | 1.0 | 0.3 | 0.9 | RouletteSelection   | DiversitySurvival | OnePointCrossover | Nem | f(2.9951, ..., -3.2211)=10071.55 | f(1.0004, ..., 1.0024)=100.002 | 0.000477 |
| 100 | 10 | 0.2 | 0.3 | 0.9 | TournamentSelection | RelativeSurvival | MultiPointCrossover | Nem | f(3.5511, ..., 1.5571)=11122.11 | f(-0.0044, ..., 1.0031)=100.008 | 0.011551 |
| 50  | 100| 1.0 | 0.3 | 0.9 | RouletteSelection   | RankSurvival | OnePointCrossover | Nem | f(-4.7741, ..., 2.7711)=12112.44 | f(0.9988, ..., 0.9971)=99.999 | 0.004771 |

TSP(8) - Konvergencia vizsgálat
| G | K | Mut | Cross | Sel | Surv | XO | Term | Start | Best | t |
|---|---|-----|-------|-----|---------|-----|---------|--------|--------|---------|
| 100 | 100 | 0.1 | 0.9 | Roulette | FitnessRank | Order | MaxGen | 33 | 26 | 0.016804 |
| 200 | 100 | 0.1 | 0.9 | Roulette | FitnessRank | Order | MaxGen | 31 | 26 | 0.015985 |
| 200 | 50  | 0.1 | 0.7 | Tournament | FitnessRank | Order | MaxGen | 34 | 26 | 0.011899 |
| 50  | 100 | 0.1 | 0.9 | Roulette | FitnessRank | Order | MaxGen | 34 | 26 | 0.015213 |
| 100 | 20  | 0.1 | 0.7 | Tournament | FitnessRank | Order | MaxGen | 29 | 26 | 0.025862 |
| 50  | 50  | 0.1 | 0.7 | Tournament | FitnessRank | Order | MaxGen | 34 | 26 | 0.011482 |
| 200 | 100 | 0.1 | 0.9 | Roulette | FitnessRank | Order | MaxGen | 38 | 26 | 0.008085 |
| 100 | 50  | 0.1 | 0.7 | Roulette | FitnessRank | Order | MaxGen | 31 | 26 | 0.031027 |
| 100 | 50  | 0.1 | 0.7 | Tournament | FitnessRank | Order | MaxGen | 31 | 26 | 0.016263 |
| 50  | 50  | 0.1 | 0.7 | Roulette | FitnessRank | Order | MaxGen | 30 | 26 | 0.039204 |

TSP(8) - Paraméterhatások
| G | K | Mut | Cross | Sel | Surv | XO | Term | Start | Best | t |
|---|---|-----|-------|------|-----------|---------|-----------|--------|--------|---------|
| 50  | 50  | 0.3 | 0.7 | Roulette   | FitnessRank | Order | MaxGen | 32 | 26 | 0.005622 |
| 50  | 20  | 0.3 | 0.9 | Roulette   | FitnessRank | Order | MaxGen | 32 | 26 | 0.014773 |
| 50  | 20  | 0.3 | 0.9 | Tournament | FitnessRank | Order | MaxGen | 34 | 26 | 0.018974 |
| 200 | 50  | 0.3 | 0.9 | Tournament | FitnessRank | Order | MaxGen | 31 | 26 | 0.031857 |
| 200 | 50  | 0.1 | 0.7 | Tournament | FitnessRank | Order | MaxGen | 32 | 26 | 0.007415 |
| 50  | 100 | 0.1 | 0.7 | Roulette   | FitnessRank | Order | MaxGen | 28 | 26 | 0.035578 |
| 75  | 250 | 0.1 | 0.85| Roulette   | FitnessRank | CX    | NoImprovement | 22011 | 20144 | 0.644000 |
| 30  | 80  | 0.2 | 0.7 | Random     | Survival    | OX    | TimeTerm | 25000 | 21044 | 0.102000 |
| 50  | 150 | 0.1 | 0.8 | Tournament | Fitness     | PMX   | NoImprove | 19200 | 18311 | 0.289000 |
| 60  | 140 | 0.08| 0.82| Roulette   | Elitism     | CX    | GenTerm | 19399 | 17801 | 0.277000 |

TSP(8) - Szelekciós módszerek vizsgálata
| G | K | Mut | Cross | Sel | Surv | XO | Term | Start | Best | t |
|---|---|-----|-------|----------|-----------|--------|-----------|--------|--------|---------|
| 100 | 20  | 0.1 | 0.7 | Tournament | FitnessRank | Order | MaxGen | 34 | 26 | 0.055726 |
| 100 | 50  | 0.1 | 0.7 | Tournament | FitnessRank | Order | MaxGen | 27 | 26 | 0.091199 |
| 50  | 20  | 0.1 | 0.7 | Roulette   | FitnessRank | Order | MaxGen | 35 | 26 | 0.535314 |
| 50  | 20  | 0.1 | 0.7 | Roulette   | FitnessRank | Order | MaxGen | 35 | 26 | 0.075544 |
| 50  | 20  | 0.1 | 0.7 | Tournament | FitnessRank | Order | MaxGen | 36 | 26 | 0.055726 |
| 100 | 50  | 0.3 | 0.9 | Tournament | FitnessRank | Order | MaxGen | 34 | 26 | 0.011482 |
| 200 | 100 | 0.1 | 0.9 | Roulette   | FitnessRank | Order | MaxGen | 31 | 26 | 0.015985 |
| 100 | 50  | 0.1 | 0.7 | Roulette   | FitnessRank | Order | MaxGen | 31 | 26 | 0.031027 |
| 40  | 120 | 0.15| 0.75| Rank       | Survival    | OX    | TimeTerm | 19292 | 18411 | 0.188000 |
| 120 | 160 | 0.03| 0.88| Rank       | Fitness     | OX    | NoImprove | 20111 | 18944 | 0.478000 |

TSP(20) - Konvergencia vizsgálat
| G | K | Mut | Cross | Sel | Surv | XO | Elit | Term | Start | Best | t |
|---|---|-----|-------|---------------------|---------------------|----------------|------|---------------------------|--------|--------|---------|
| 50 | 20 | 0.1 | 0.7 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 824 | 476 | 0.120042 |
| 50 | 20 | 0.1 | 0.7 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 959 | 601 | 0.018085 |
| 50 | 20 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 866 | 431 | 0.137828 |
| 50 | 20 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 862 | 557 | 0.043067 |
| 50 | 20 | 0.1 | 0.9 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 980 | 570 | 0.024474 |
| 50 | 20 | 0.1 | 0.9 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 851 | 460 | 0.015438 |
| 50 | 20 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 814 | 471 | 0.019972 |
| 50 | 20 | 0.1 | 0.7 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 922 | 615 | 0.050118 |
| 50 | 20 | 0.1 | 0.9 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 803 | 421 | 0.082505 |
| 50 | 20 | 0.1 | 0.7 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 878 | 636 | 0.081113 |

TSP(20) - Paraméterhatások
| G | K | Mut | Cross | Sel | Surv | XO | Elit | Term | Start | Best | t |
|---|---|-----|-------|---------------------|---------------------|----------------|------|---------------------------|--------|--------|---------|
| 100 | 50 | 0.1 | 0.9 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 790 | 530 | 0.077157 |
| 200 | 50 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 870 | 441 | 0.009368 |
| 50 | 20 | 0.3 | 0.7 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 758 | 514 | 0.005123 |
| 50 | 20 | 0.3 | 0.9 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 793 | 511 | 0.006771 |
| 200 | 20 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 862 | 464 | 0.006728 |
| 200 | 20 | 0.1 | 0.7 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 941 | 633 | 0.009368 |
| 100 | 50 | 0.1 | 0.7 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 817 | 495 | 0.018562 |
| 100 | 20 | 0.1 | 0.9 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 851 | 542 | 0.055130 |
| 50 | 20 | 0.1 | 0.9 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 820 | 614 | 0.013403 |
| 100 | 20 | 0.1 | 0.9 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 838 | 540 | 0.029015 |

TSP(20) - Szelekciós módszerek vizsgálata
| G | K | Mut | Cross | Sel | Surv | XO | Elit | Term | Start | Best | t |
|---|---|-----|-------|---------------------|---------------------|----------------|------|---------------------------|--------|--------|---------|
| 50 | 20 | 0.1 | 0.7 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 824 | 476 | 0.120042 |
| 50 | 20 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 866 | 431 | 0.137828 |
| 50 | 20 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 862 | 557 | 0.043067 |
| 50 | 20 | 0.1 | 0.9 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 980 | 570 | 0.024474 |
| 50 | 20 | 0.1 | 0.9 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 851 | 460 | 0.015438 |
| 50 | 20 | 0.1 | 0.7 | RouletteSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 922 | 615 | 0.050118 |
| 50 | 20 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 803 | 421 | 0.082505 |
| 200 | 50 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 870 | 441 | 0.009368 |
| 100 | 20 | 0.1 | 0.9 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Igen | MaxGenerationsTermination | 851 | 542 | 0.055130 |
| 100 | 50 | 0.1 | 0.7 | TournamentSelection | FitnessRankSurvival | OrderCrossover | Nem | MaxGenerationsTermination | 807 | 422 | 0.020199 |
