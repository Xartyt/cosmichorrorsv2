# CosmicHorror (Minecraft 1.21.4, Fabric) - horror sunucusu modu

Derleme (JDK 21, once bir kez: gradle wrapper --gradle-version 8.12):
- Normal: ./gradlew build                 -> build/libs/CosmicHorror-1.0.0.jar
- Admin:  ./gradlew build -Pvariant=admin -> build/libs/CosmicHorrorAdmin-1.0.0.jar
Test: ./gradlew runClient  (admin icin sonuna -Pvariant=admin)

KURULUM (onemli):
- SUNUCU: normal CosmicHorror.jar + Fabric API
- OYUNCULAR: normal CosmicHorror.jar + Fabric API
- ADMIN (sen): CosmicHorrorAdmin.jar + Fabric API  (normal jar'i KALDIR; ikisi birlikte calismaz)

Ozellikler: sinema seritleri, kilitli FOV (63), ara sira kalp/durum cubugu titremesi,
F3 koordinat bozulmasi, Esc menusunde "Kacamazsin", uzaktan jumpscare.
Admin paneli: Sol Alt + Sol Shift. Jumpscare yetkisi: sunucuda op seviyesi 2.
Komut blogu icin: /jumpscare <oyuncu|@a>
Oyuncu ayari: /cosmichorror safe  (strobe yerine yumusak parlama - fotosensitif oyuncular icin)
