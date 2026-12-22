package com.latihan.comicmp1.data

import com.latihan.comicmp1.R
import com.latihan.comicmp1.model.Comic

/**
 * Data 12 komik populer yang diambil dari API Komiku (stream.debian.web.id)
 * beserta aset gambar sampul yang disimpan secara lokal di res/drawable.
 */
object ComicData {

    val comics: List<Comic> = listOf(
        Comic(
            id = 1,
            slug = "ao-ashi",
            title = "Ao Ashi",
            indonesianTitle = "Ao Ashi: Pemain Muda",
            category = "Manga",
            genre = "Drama, Olahraga",
            status = "Ongoing",
            author = "Yūgo Kobayashi",
            totalChapters = "410 Chapter",
            ageRating = "13+",
            shortDescription = "Ashito Aoi, remaja berbakat sepak bola dari kota kecil, berjuang menembus klub elit di Tokyo.",
            synopsis = "Ao Ashi mengikuti kisah Ashito Aoi, seorang remaja dengan bakat sepak bola luar biasa yang berasal dari kota kecil. Meski hidup dalam lingkungan yang sederhana, Ashito memiliki mimpi besar untuk menjadi pemain sepak bola profesional dan bergabung dengan klub elit di Tokyo.\n\nPerjalanan Ashito penuh dengan tantangan mulai dari menghadapi persaingan sengit, adaptasi dengan gaya permainan baru, hingga mengatasi tekanan mental di dunia sepak bola tingkat tinggi. Dalam prosesnya, Ashito bertemu dengan pelatih dan teman baru yang membantunya mengasah kemampuan dan karakter sebagai seorang atlet muda.",
            coverResId = R.drawable.cover_komiku_01
        ),
        Comic(
            id = 2,
            slug = "black-clover-indonesia",
            title = "Black Clover",
            indonesianTitle = "Klover Hitam",
            category = "Manga",
            genre = "Aksi, Fantasi",
            status = "Ongoing",
            author = "Yūki Tabata",
            totalChapters = "392 Chapter",
            ageRating = "13+",
            shortDescription = "Asta yang terlahir tanpa sihir bertekad menjadi Raja Penyihir bersama rival sekaligus sahabatnya, Yuno.",
            synopsis = "Bersetting di dunia di mana sihir adalah bagian penting dalam kehidupan sehari-hari, cerita ini mengikuti Asta, seorang anak laki-laki yang terlahir tanpa kemampuan sihir. Meski begitu, dia bermimpi menjadi Raja Penyihir, sosok terkuat yang melindungi kerajaan.\n\nDengan tekad yang kuat dan semangat pantang menyerah, Asta berusaha mengalahkan segala rintangan termasuk persaingan dengan Yuno yang sangat berbakat. Melalui latihan keras dan kerja sama dengan Ksatria Sihir, Asta membuktikan bahwa keberanian dan kerja keras bisa mengalahkan keterbatasan.",
            coverResId = R.drawable.cover_komiku_02
        ),
        Comic(
            id = 3,
            slug = "overgeared-new",
            title = "Overgeared New",
            indonesianTitle = "Kerja Keras Tanpa Henti",
            category = "Manhwa",
            genre = "Fantasi, Game VR",
            status = "Ongoing",
            author = "Park Saenal",
            totalChapters = "354 Chapter",
            ageRating = "15+",
            shortDescription = "Shin Youngwoo menemukan buku legenda pandai besi di game VR Satisfy yang mengubah hidupnya.",
            synopsis = "Overgeared New menceritakan kisah Shin Youngwoo yang awalnya dianggap gagal dalam kehidupannya. Namun, setelah menemukan game virtual reality bernama Satisfy dan mendapatkan buku legenda tentang pembuatan senjata, hidupnya berubah total.\n\nDalam dunia game, ia memanfaatkan kecerdasan dan kreativitasnya untuk menjadi pandai besi terbaik sekaligus pemain terkuat. Melalui berbagai tantangan dan konflik dengan pemain lain, Shin membangun reputasi, persahabatan, dan aliansi yang kuat.",
            coverResId = R.drawable.cover_komiku_03
        ),
        Comic(
            id = 4,
            slug = "full-time-awakening",
            title = "Full-Time Awakening",
            indonesianTitle = "Kebangkitan Penuh Waktu",
            category = "Manhua",
            genre = "Fantasi, Aksi",
            status = "Ongoing",
            author = "Jai",
            totalChapters = "176 Chapter",
            ageRating = "13+",
            shortDescription = "Seorang pemuda membangkitkan kekuatan luar biasa dan berjuang menjaga keseimbangan dunia.",
            synopsis = "Cerita ini mengikuti perjalanan seorang pemuda yang tanpa sengaja menemukan kekuatan luar biasa yang mengubah kehidupannya secara dramatis. Dalam upayanya menguasai kemampuan baru ini, dia harus menghadapi berbagai tantangan dan musuh yang ingin memanfaatkan kekuatan tersebut untuk tujuan jahat.\n\nSeiring waktu berjalan, sang protagonis bergabung dengan kelompok yang memiliki misi serupa untuk menjaga keseimbangan dunia. Bersama mereka, ia belajar bahwa kebangkitan penuh waktu bukan hanya tentang kekuatan fisik, tetapi juga tentang keberanian menghadapi masa depan.",
            coverResId = R.drawable.cover_komiku_04
        ),
        Comic(
            id = 5,
            slug = "magic-emperor",
            title = "Magic Emperor",
            indonesianTitle = "Kaisar Sihir",
            category = "Manhua",
            genre = "Fantasi, Strategi",
            status = "Ongoing",
            author = "Rui Tsukiyo",
            totalChapters = "959 Chapter",
            ageRating = "15+",
            shortDescription = "Pemuda dengan sihir tingkat tinggi terlahir kembali di dunia penuh intrik politik dan pertarungan.",
            synopsis = "Magic Emperor menceritakan kisah seorang pemuda yang terlahir kembali dengan keahlian sihir tingkat tinggi di dunia fantasi yang dipenuhi konflik dan intrik politik. Dengan kekuatan sihir yang luar biasa, ia berusaha membangun kekaisaran yang damai sekaligus menghadapi berbagai ancaman dari dalam maupun luar kerajaannya.\n\nDalam perjalanannya, sang Kaisar tidak hanya bertarung menghadapi musuh, tetapi juga menggali misteri masa lalu serta memahami arti kekuasaan dan tanggung jawab sebagai pemimpin sejati.",
            coverResId = R.drawable.cover_komiku_05
        ),
        Comic(
            id = 6,
            slug = "komik-one-piece-indo",
            title = "One Piece",
            indonesianTitle = "One Piece: Harta Karun Legendaris",
            category = "Manga",
            genre = "Aksi, Petualangan",
            status = "Ongoing",
            author = "Eiichiro Oda",
            totalChapters = "1221 Chapter",
            ageRating = "10+",
            shortDescription = "Petualangan Monkey D. Luffy dan kru Topi Jerami mencari harta karun legendaris One Piece.",
            synopsis = "One Piece mengikuti petualangan Monkey D. Luffy, seorang pemuda yang bermimpi menjadi Raja Bajak Laut dengan menemukan harta karun legendaris bernama One Piece. Dalam perjalanannya, Luffy membentuk kru yang terdiri dari berbagai karakter unik dan kuat dengan impian masing-masing.\n\nBersama-sama, mereka menghadapi berbagai rintangan, musuh tangguh, kerajaan, bajak laut lain, dan Pemerintah Dunia. Cerita ini mengangkat nilai persahabatan, keberanian, dan semangat pantang menyerah.",
            coverResId = R.drawable.cover_komiku_06
        ),
        Comic(
            id = 7,
            slug = "tokyo%e5%8d%8drevengers",
            title = "Tokyo卍Revengers",
            indonesianTitle = "Tokyo Pembalasan",
            category = "Manga",
            genre = "Aksi, Drama, Time Travel",
            status = "Tamat",
            author = "Ken Wakui",
            totalChapters = "285 Chapter",
            ageRating = "15+",
            shortDescription = "Takemichi melakukan perjalanan waktu ke masa SMA demi menyelamatkan Hinata dari tragedi geng Tokyo Manji.",
            synopsis = "Tokyo Pembalasan mengisahkan Takemichi Hanagaki, pria berusia dua puluh enam tahun yang mengetahui mantan pacarnya, Hinata Tachibana, meninggal dunia akibat kekerasan geng Tokyo Manji. Dengan tekad kuat, Takemichi secara misterius kembali ke masa SMA-nya untuk mengubah masa lalu.\n\nDalam upaya memperbaiki sejarah, Takemichi harus menghadapi konflik antar geng, mengungkap rahasia di balik kekuasaan Tokyo Manji, serta menemukan kekuatan sejati untuk melawan takdir kelam.",
            coverResId = R.drawable.cover_komiku_07
        ),
        Comic(
            id = 8,
            slug = "disastrous-necromancer",
            title = "Disastrous Necromancer",
            indonesianTitle = "Penyihir Nekromansi yang Menghancurkan",
            category = "Manhua",
            genre = "Fantasi, Aksi",
            status = "Ongoing",
            author = "Yomana Yomana",
            totalChapters = "329 Chapter",
            ageRating = "15+",
            shortDescription = "Nekromancer muda membangkitkan kekuatan gelap melebihi kendalinya dan harus melindungi dunia.",
            synopsis = "Disastrous Necromancer mengikuti kisah seorang nekromancer muda yang tanpa sengaja membangkitkan kekuatan gelap yang melebihi kendalinya. Berjuang mengendalikan kemampuan barunya, ia harus menghadapi konsekuensi kekacauan yang terjadi di dunia sekitar.\n\nDengan bantuan teman-teman baru dan tekad yang kuat, sang nekromancer berusaha memperbaiki kesalahannya sekaligus melindungi dunia dari kehancuran yang lebih besar dan musuh-musuh yang mengincar kekuatannya.",
            coverResId = R.drawable.cover_komiku_08
        ),
        Comic(
            id = 9,
            slug = "manga-one-punch-man",
            title = "One Punch Man",
            indonesianTitle = "Satu Pukulan",
            category = "Manga",
            genre = "Aksi, Komedi",
            status = "Ongoing",
            author = "ONE",
            totalChapters = "349 Chapter",
            ageRating = "13+",
            shortDescription = "Saitama, pahlawan super yang selalu mengalahkan musuh hanya dengan satu pukulan.",
            synopsis = "One Punch Man mengikuti kisah Saitama, seorang pahlawan yang bisa mengalahkan musuh hanya dengan satu pukulan. Meskipun kekuatannya luar biasa, ia merasa bosan karena tidak ada lawan yang sepadan.\n\nPetualangannya dimulai saat ia bergabung dengan Asosiasi Pahlawan dan bertemu berbagai pahlawan serta monster unik. Meski sering diremehkan, Saitama terus melindungi warga dan mencari arti sesungguhnya dari menjadi seorang pahlawan.",
            coverResId = R.drawable.cover_komiku_09
        ),
        Comic(
            id = 10,
            slug = "ill-spend-my-fortune-to-become-the-strongest-before-the-game-ends",
            title = "I'll Spend My Fortune to Become the Strongest",
            indonesianTitle = "Kuhabiskan Hartaku untuk Menjadi Terkuat",
            category = "Manhua",
            genre = "Fantasi, Survival",
            status = "Ongoing",
            author = "Studio Komiku",
            totalChapters = "31 Chapter",
            ageRating = "15+",
            shortDescription = "Di dunia yang berubah menjadi arena permainan mematikan, kekayaan menjadi senjata utama bertahan hidup.",
            synopsis = "Ketika dunia berubah menjadi arena permainan mematikan, seorang pemuda menyadari bahwa uang adalah satu-satunya keunggulan yang masih bisa ia gunakan. Dengan waktu yang terus berjalan, ia memutuskan menghabiskan seluruh hartanya untuk membeli kemampuan dan perlengkapan demi menjadi pemain terkuat sebelum batas akhir permainan tiba.\n\nDi tengah monster, jebakan, dan persaingan brutal, ia harus membuktikan bahwa strategi, keberanian, dan keputusan cepat sama pentingnya dengan kekayaan.",
            coverResId = R.drawable.cover_komiku_10
        ),
        Comic(
            id = 11,
            slug = "sousou-no-frieren",
            title = "Sousou no Frieren",
            indonesianTitle = "Perjalanan Frieren Setelah Kekalahan Iblis",
            category = "Manga",
            genre = "Fantasi, Petualangan, Drama",
            status = "Ongoing",
            author = "Kanehito Yamada",
            totalChapters = "147 Chapter",
            ageRating = "15+",
            shortDescription = "Elf penyihir Frieren memulai perjalanan baru demi memahami arti waktu, persahabatan, dan kenangan.",
            synopsis = "Sousou no Frieren mengisahkan perjalanan seorang elf bernama Frieren yang telah menghabiskan bertahun-tahun berpetualang bersama kelompok pahlawan manusia dalam pertempuran melawan Raja Iblis. Setelah kemenangan besar tersebut, Frieren mulai menyadari betapa cepat waktu berlalu sementara teman-teman manusianya menua dan pergi.\n\nIa pun memutuskan memulai perjalanan baru untuk memahami nilai kehidupan dan kenangan bersama mereka, sembari bertemu rekan-rekan baru serta menghadapi tantangan yang menguji pemahamannya tentang emosi dan kemanusiaan.",
            coverResId = R.drawable.cover_komiku_11
        ),
        Comic(
            id = 12,
            slug = "reincarnation-of-the-suicidal-battle-god",
            title = "Reincarnation of the Suicidal Battle God",
            indonesianTitle = "Reinkarnasi Dewa Pertempuran",
            category = "Manhwa",
            genre = "Fantasi, Aksi",
            status = "Ongoing",
            author = "Jang Seung-Jin",
            totalChapters = "112 Chapter",
            ageRating = "15+",
            shortDescription = "Pendekar legendaris mendapat kesempatan kedua hidup kembali untuk mengubah takdir kelam dunia.",
            synopsis = "Cerita ini mengikuti perjalanan seorang pendekar yang mendapat kesempatan kedua untuk hidup kembali di dunia baru dengan kekuatan jauh lebih hebat serta pengetahuan mendalam tentang seni bertarung. Dalam hidup barunya, ia bertekad mengubah nasib dan menghadapi musuh kuat serta intrik politik kompleks.\n\nDengan kemampuan unik dan tekad baja, ia berupaya mengatasi rintangan demi rintangan sambil menggali misteri besar yang mengikat kehidupan sebelumnya.",
            coverResId = R.drawable.cover_komiku_12
        )
    )

    fun getComicById(id: Int): Comic? = comics.find { it.id == id }
}
