package com.example.data.book

import com.example.domain.engine.CheiroCalculator
import com.example.domain.model.CompoundNumberInterpretation
import com.example.domain.model.VibrationPolarity

internal object CheiroCompoundPartTwo {

    // Per Cheiro's Book of Numbers: 33..52 borrow from their lower harmonic root key,
    // EXCEPT 37, 43, and 51 which hold unique original meanings designated by Cheiro.
    val entries: List<CompoundNumberInterpretation> = listOf(
        CompoundNumberInterpretation(
            number = 33,
            rootNumber = 6,
            borrowedFrom = 24,
            title = "هم‌تراز با 24: مهر، هماهنگی و گشایش",
            esotericSymbol = "پشتوانه مضاعف مشتری در پناه زهره",
            polarity = VibrationPolarity.FORTUNATE,
            summary = "برگرفته از عدد 24؛ خوش‌یمن برای عشق، آموزش، روابط پاک و پیشرفت مالی.",
            detailedInterpretation = "طبق قاعده کتاب کایرو، عدد 33 معنای عدد پایه خود یعنی 24 را به ارث می‌برد. پیوند دو مشتری (3+3) به زهره (6) می‌رسد و نوید یاری اطرافیان، کامیابی در روابط و شکوفایی در کارهای هنری و مشورتی می‌دهد.",
            counsel = "از حسن نیت و گرمای کلام خود برای ساختن پیوندهای پایدار بهره ببرید."
        ),
        CompoundNumberInterpretation(
            number = 34,
            rootNumber = 7,
            borrowedFrom = 25,
            title = "هم‌تراز با 25: قدرت برخاسته از تجربه",
            esotericSymbol = "قطب‌نمای آزموده در آب‌های عمیق",
            polarity = VibrationPolarity.BALANCED,
            summary = "برگرفته از عدد 25؛ بلوغ فکری و استواری تدریجی پس از تجربه‌های اولیه.",
            detailedInterpretation = "در نظام کایرو، عدد 34 دقیقاً همان مسیر عدد 25 را بازتاب می‌دهد: بصیرت عمیق، نگاه تحلیلی و موفقیت پایداری که با گذر زمان و پختگی تجربه به دست می‌آید.",
            counsel = "بر پشتکار آرام و پژوهش عمیق تکیه کنید؛ زمان به سود شما حرکت می‌کند."
        ),
        CompoundNumberInterpretation(
            number = 35,
            rootNumber = 8,
            borrowedFrom = 26,
            title = "هم‌تراز با 26: هشدارهای شراکت",
            esotericSymbol = "لنگر آهنین در معاملات پرمسئولیت",
            polarity = VibrationPolarity.WARNING,
            summary = "برگرفته از عدد 26؛ هشدار جدی در شراکت‌های مالی، قراردادها و اعتماد نابجا.",
            detailedInterpretation = "کایرو عدد 35 را هم‌معنی با 26 می‌داند. با وجود توان بالا در سازمان‌دهی، خطر زیان از راه شراکت‌های ناسالم، مشورت نادرست یا تعهدات مالی بی‌پشتوانه وجود دارد.",
            counsel = "تمام امور مالی و حقوقی را با وسواس مکتوب کنید و از قمار مالی بپرهیزید."
        ),
        CompoundNumberInterpretation(
            number = 36,
            rootNumber = 9,
            borrowedFrom = 27,
            title = "هم‌تراز با 27: عصای اقتدار",
            esotericSymbol = "مشعل زرین بر فراز افق‌های گسترده",
            polarity = VibrationPolarity.FORTUNATE,
            summary = "برگرفته از عدد 27؛ قدرت فکری خلاق، فرماندهی و کامیابی در کارهای فکری.",
            detailedInterpretation = "عدد 36 بر پایه عدد 27 تفسیر می‌شود و ترکیبی نیرومند از مشتری (3) و زهره (6) در قالب مریخ (9) است. ایده‌های اصیل و جسورانه این عدد سرانجام به اقتدار و احترام می‌رسند.",
            counsel = "بر استقلال فکری خود بایستید و طرح‌های بزرگ را با شجاعت اجرا کنید."
        ),
        CompoundNumberInterpretation(
            number = 37,
            rootNumber = 1,
            borrowedFrom = null,
            title = "دوستی‌های شاهانه و پیوندهای فرخنده (کلید مستقل کایرو)",
            esotericSymbol = "دو ستاره هم‌مدار در هم‌نشینی جاودانه",
            polarity = VibrationPolarity.FORTUNATE,
            summary = "یکی از سه عدد ویژه بالای 32 در کتاب کایرو؛ بسیار فرخنده برای عشق، دوستی و شراکت.",
            detailedInterpretation = "کایرو برای عدد 37 جایگاهی مستقل و ممتاز قائل شده است. این عدد دارای قدرتی شگرف و خوش‌یمن در جلب دوستی‌های وفادار، عشق عمیق و پیوندهای همکاری پربرکت است و به ریشه خورشیدی 1 بازمی‌گردد.",
            counsel = "بر دوستی‌های اصیل و همکاری‌های هم‌دلانه سرمایه‌گذاری کنید؛ پیوندهای شما مایه اعتلا هستند."
        ),
        CompoundNumberInterpretation(
            number = 38,
            rootNumber = 2,
            borrowedFrom = 29,
            title = "هم‌تراز با 29: مه ابهام و آزمون وفا",
            esotericSymbol = "هلال ماه در پشت ابرهای گذرا",
            polarity = VibrationPolarity.WARNING,
            summary = "برگرفته از عدد 29؛ تردید عاطفی و لزوم هوشیاری در برابر وعده‌های ناپایدار.",
            detailedInterpretation = "طبق ساختار کایرو، عدد 38 ویژگی‌های عدد 29 را بازمی‌تاباند: لطافت و شهود قوی، در کنار احتمال ناامیدی از دوستان بی‌ثبات یا تردید در تصمیم‌های عاطفی.",
            counsel = "تصمیم‌های عاطفی و مالی را تنها بر شواهد روشن و آزموده بنا کنید."
        ),
        CompoundNumberInterpretation(
            number = 39,
            rootNumber = 3,
            borrowedFrom = 30,
            title = "هم‌تراز با 30: آینه اندیشمند",
            esotericSymbol = "طومار گشوده در کنار اسطرلاب برنجی",
            polarity = VibrationPolarity.BALANCED,
            summary = "برگرفته از عدد 30؛ قدرت فکری والا، فلسفه و تحلیل عمیق.",
            detailedInterpretation = "عدد 39 بر اساس عدد 30 تفسیر می‌شود و ذهن فلسفی، بی‌نیازی نسبی از هیاهوی مادی و تمرکز بر کمال اندیشه و بیان اصولی را نشان می‌دهد.",
            counsel = "بصیرت فکری خویش را در پروژه‌های کاربردی و ماندگار متجلی سازید."
        ),
        CompoundNumberInterpretation(
            number = 40,
            rootNumber = 4,
            borrowedFrom = 31,
            title = "هم‌تراز با 31: معمار خلوت‌گزین",
            esotericSymbol = "سنگ‌های تراش‌خورده در سکوت و دقت",
            polarity = VibrationPolarity.BALANCED,
            summary = "برگرفته از عدد 31؛ تمرکز درونی، خلاقیت مستقل و دوری از جمع‌های سطحی.",
            detailedInterpretation = "عدد 40 هم‌ردیف عدد 31 است و گرایش به تفکر عمیق، کار مستقل و ترجیح عمق بر هیاهوی ظاهری را بازگو می‌کند.",
            counsel = "دستاورهای فکری خود را با جهان به اشتراک بگذارید تا انزوا مانع شناخته‌شدنتان نشود."
        ),
        CompoundNumberInterpretation(
            number = 41,
            rootNumber = 5,
            borrowedFrom = 32,
            title = "هم‌تراز با 32: پیک چابک و اقناع",
            esotericSymbol = "پیک تیزپا با پیام‌های فرخنده",
            polarity = VibrationPolarity.FORTUNATE,
            summary = "برگرفته از عدد 32؛ کامیابی در بیان، تجارت و دیپلماسی به شرط استقلال رای.",
            detailedInterpretation = "در کتاب کایرو، عدد 41 معنای عدد 32 را تکرار می‌کند: جذبه در ارتباطات، هوش سریع و موفقیت در کارهای جمعی تا زمانی که فرد بر قضاوت شخصی خود پایدار بماند.",
            counsel = "بر رای مستقل خود استوار بمانید و شتاب‌های پراکنده را متمرکز کنید."
        ),
        CompoundNumberInterpretation(
            number = 42,
            rootNumber = 6,
            borrowedFrom = 24,
            title = "هم‌تراز با 24: کانون مهر و سازندگی",
            esotericSymbol = "باغی آراسته با نظم و موسیقی",
            polarity = VibrationPolarity.FORTUNATE,
            summary = "برگرفته از عدد 24 (و 33)؛ خوش‌یمن برای عشق، هنر، خانواده و گشایش مالی.",
            detailedInterpretation = "عدد 42 در ردیف 24 و 33 قرار می‌گیرد و برکت محبت، یاری افراد نیک‌نهاد و آرامش هنرمندانه را به ریشه زهره (6) می‌آورد.",
            counsel = "زیبایی و صمیمیت را در کانون کار و خانواده پاس بدارید."
        ),
        CompoundNumberInterpretation(
            number = 43,
            rootNumber = 7,
            borrowedFrom = null,
            title = "طوفان، شورش و دگرگونی (کلید مستقل کایرو)",
            esotericSymbol = "فانوسی استوار بر فراز موج‌های طوفانی",
            polarity = VibrationPolarity.WARNING,
            summary = "یکی از سه عدد ویژه بالای 32 در کایرو؛ نماد شورش، برهم‌خوردن نظم و آزمون‌های سخت.",
            detailedInterpretation = "کایرو عدد 43 را به‌صورت مستقل عددی پرآشوب و نامساعد معرفی می‌کند که با انقلاب، جدال، شکست‌های ناگهانی و گسست پیوندها همراه است—مگر آنکه فرد با آرامش درونی و دوری از ستیزهای بیهوده از آن عبور کند.",
            counsel = "در برابر تنش‌ها خونسردی راهبردی داشته باشید و از درگیری‌های فرساینده کناره‌گیری کنید."
        ),
        CompoundNumberInterpretation(
            number = 44,
            rootNumber = 8,
            borrowedFrom = 26,
            title = "هم‌تراز با 26: ستون‌های مضاعف آزمون",
            esotericSymbol = "دو ستون سنگین در برابر جزر و مد",
            polarity = VibrationPolarity.WARNING,
            summary = "برگرفته از عدد 26؛ قدرت تحمل بالا همراه با هشدار در شراکت‌ها و امور مالی.",
            detailedInterpretation = "در جدول کایرو، عدد 44 معنای عدد 26 را بازتاب می‌دهد. با وجود توان اجرایی فراوان، نیاز به مراقبت شدید در پیمان‌های مالی، ضمانت‌ها و انتخاب همکاران دارد.",
            counsel = "با شفافیت مالی کامل حرکت کنید و مسئولیت‌های سنگین دیگران را کورکورانه نپذیرید."
        ),
        CompoundNumberInterpretation(
            number = 45,
            rootNumber = 9,
            borrowedFrom = 27,
            title = "هم‌تراز با 27: فرماندهی اندیشمندانه",
            esotericSymbol = "شاخه زیتون در کنار تیغه آبدیده",
            polarity = VibrationPolarity.FORTUNATE,
            summary = "برگرفته از عدد 27 (و 36)؛ اقتدار فکری، شجاعت و کامیابی پس از تلاش.",
            detailedInterpretation = "عدد 45 بر پایه 27 خوانده می‌شود و ترکیب نظم (4) و هوش عطارد (5) را در شجاعت مریخ (9) به پیروزی و اعتبار می‌رساند.",
            counsel = "با قاطعیت رهبری کنید اما نرمش انسانی را از یاد نبرید."
        ),
        CompoundNumberInterpretation(
            number = 46,
            rootNumber = 1,
            borrowedFrom = 37,
            title = "هم‌تراز با 37: پیوند تاجدار",
            esotericSymbol = "درخشش خورشید بر پیمان‌های استوار",
            polarity = VibrationPolarity.FORTUNATE,
            summary = "برگرفته از عدد 37؛ دوستی‌های مبارک، عشق صمیمی و حمایت در مسیر پیشرفت.",
            detailedInterpretation = "عدد 46 مستقیم از کلید ویژه 37 نیرو می‌گیرد و نوید دوستی‌های عمیق، شراکت‌های موفق و پیشروی مطمئن زیر پرتو خورشید (1) را می‌دهد.",
            counsel = "پیمان‌های وفادارانه را گرامی بدارید و با گام‌های مطمئن پیش بتازید."
        ),
        CompoundNumberInterpretation(
            number = 47,
            rootNumber = 2,
            borrowedFrom = 29,
            title = "هم‌تراز با 29: جریان ژرف و آزمون اعتماد",
            esotericSymbol = "جریان‌های زیرسطحی اقیانوس زیر نور ماه",
            polarity = VibrationPolarity.WARNING,
            summary = "برگرفته از عدد 29 (و 38)؛ عمق شهودی همراه با هشدار در انتخاب یاران.",
            detailedInterpretation = "در سنت کایرو، عدد 47 همانند 29 و 38 از دشواری اعتماد، تردیدهای عاطفی و ضرورت پالایش دایره دوستان خبر می‌دهد.",
            counsel = "بصیرت خود را با قراردادها و ارتباطات شفاف همراه سازید."
        ),
        CompoundNumberInterpretation(
            number = 48,
            rootNumber = 3,
            borrowedFrom = 30,
            title = "هم‌تراز با 30: حکیم سنجیده",
            esotericSymbol = "ترازوی برنجی زیر ستاره مشتری",
            polarity = VibrationPolarity.BALANCED,
            summary = "برگرفته از عدد 30 (و 39)؛ ذهن سنجیده، فلسفی و مستقل از داوری سطحی.",
            detailedInterpretation = "عدد 48 بر پایه 30 خوانده می‌شود و متفکری دقیق، باوقار و خلاق می‌سازد که ارزش کارهایش در عمق و پایداری اندیشه اوست.",
            counsel = "جدیت و انضباط را با گشاده‌رویی و عمل‌گرایی بیامیزید."
        ),
        CompoundNumberInterpretation(
            number = 49,
            rootNumber = 4,
            borrowedFrom = 31,
            title = "هم‌تراز با 31: متفکر پیشرو در خلوت",
            esotericSymbol = "فولاد آبدیده در خلوت اندیشه",
            polarity = VibrationPolarity.BALANCED,
            summary = "برگرفته از عدد 31 (و 40)؛ استقلال شدید، ذهن پژوهشگر و گرایش به مسیر فردی.",
            detailedInterpretation = "عدد 49 از عدد پایه 31 الهام می‌گیرد: نوآوری و استقلال فکری نیرومند که در حوزه‌های تخصصی و علمی درخشان است اما نباید به انزوای کامل بینجامد.",
            counsel = "انرژی پرشور نوآوری خود را به همکاری‌های سازنده پیوند بزنید."
        ),
        CompoundNumberInterpretation(
            number = 50,
            rootNumber = 5,
            borrowedFrom = 32,
            title = "هم‌تراز با 32: افق‌های آزاد",
            esotericSymbol = "بادبان‌های افراشته در بادهای بازرگانی",
            polarity = VibrationPolarity.FORTUNATE,
            summary = "برگرفته از عدد 32 (و 41)؛ توفیق در سفر، زبان، ارتباطات و ابتکار مستقل.",
            detailedInterpretation = "عدد 50 ویژگی‌های خوش‌یمن عدد 32 را در مقیاس گسترده‌تری بازتاب می‌دهد: توان بالا در اقناع، تحرک جغرافیایی و تجارت، به شرط حفظ استقلال تصمیم.",
            counsel = "اولویت‌های اصلی را گم نکنید تا تنوع فرصت‌ها به نتیجه ملموس برسد."
        ),
        CompoundNumberInterpretation(
            number = 51,
            rootNumber = 6,
            borrowedFrom = null,
            title = "جنگجو و صعود ناگهانی (کلید مستقل کایرو)",
            esotericSymbol = "شمشیر فرماندهی در میان دژ قدرت",
            polarity = VibrationPolarity.KARMIC,
            summary = "یکی از سه عدد ویژه بالای 32 در کایرو؛ قدرت رزمندگی، صعود ناگهانی و رقابت‌های تند.",
            detailedInterpretation = "کایرو برای عدد 51 معنای مستقلی آورده و آن را «جنگجو» نامیده است: این عدد قدرتی عظیم، پیشرفت ناگهانی و کامیابی در رقابت‌ها، ارتش یا رهبری به ارمغان می‌آورد؛ با این حال پیوسته در معرض خطر رقیبان پنهان یا دسیسه‌های ناگهانی قرار دارد.",
            counsel = "شجاعت و سرعت عمل را با تدبیر و مراقبت از امنیت اطراف خود همراه سازید."
        ),
        CompoundNumberInterpretation(
            number = 52,
            rootNumber = 7,
            borrowedFrom = 43,
            title = "هم‌تراز با 43: پایان چرخه و دگرگونی",
            esotericSymbol = "هفته پنجاه‌ودوم در پایان چرخه سال",
            polarity = VibrationPolarity.WARNING,
            summary = "برگرفته از عدد 43؛ پایان مرز 52 هفته‌ای کایرو، دگرگونی ناگهانی و آزمون صبر.",
            detailedInterpretation = "عدد 52 آخرین پله در مجموعه 52 عددی کایرو (متناظر با 52 هفته سال) است و از نظر ارتعاشی به عدد 43 بازمی‌گردد: نویدگر دگرگونی‌های شدید، برهم‌خوردن شرایط ایستا و نیاز به صبوری حکیمانه.",
            counsel = "گذارهای زندگی را با آرامش بپذیرید و در بحران‌ها از واکنش‌های شتاب‌زده بپرهیزید."
        )
    )
}

object CheiroCompoundNumbers {

    val all: List<CompoundNumberInterpretation> =
        CheiroCompoundPartOne.entries + CheiroCompoundPartTwo.entries

    private val byNumber: Map<Int, CompoundNumberInterpretation> = all.associateBy { it.number }

    fun findExact(number: Int): CompoundNumberInterpretation? = byNumber[number]

    fun getOrDerive(number: Int): CompoundNumberInterpretation {
        byNumber[number]?.let { return it }

        val root = CheiroCalculator.reduceToSingleDigit(number).coerceIn(1, 9)
        if (number in 1..9) {
            val single = CheiroSingleNumbers.get(number)
            return CompoundNumberInterpretation(
                number = number,
                rootNumber = number,
                title = "${single.planet} — ${single.archetype}",
                esotericSymbol = single.element,
                polarity = VibrationPolarity.FORTUNATE,
                summary = single.cheiroAxiom,
                detailedInterpretation = single.overview,
                counsel = single.characterAndMind
            )
        }

        val normalized = CheiroCalculator.normalizeCompoundForBook(number)
        val template = byNumber[normalized]
        val rootInfo = CheiroSingleNumbers.get(root)
        return CompoundNumberInterpretation(
            number = number,
            rootNumber = root,
            borrowedFrom = normalized,
            title = template?.let { "عدد $number (هم‌تراز با کلید $normalized: ${it.title})" }
                ?: "ارتعاش مرکب $number",
            esotericSymbol = template?.esotericSymbol ?: rootInfo.element,
            polarity = template?.polarity ?: VibrationPolarity.BALANCED,
            summary = "طبق روش کایرو، چون جدول مرکب در 52 متوقف می‌شود، عدد $number از راه جمع ارقام یا دورهای 9 به عدد $normalized و ریشه $root (${rootInfo.planet}) تحلیل می‌شود.",
            detailedInterpretation = (template?.detailedInterpretation ?: rootInfo.overview) +
                " عدد $number فراتر از 52 است؛ بنابراین در سنت کایرو ابتدا به هم‌تراز خود در جدول ($normalized) ارجاع داده می‌شود و نهایتاً در ریشه منفرد $root (${rootInfo.planet}) جمع‌بندی می‌گردد.",
            counsel = template?.counsel ?: rootInfo.characterAndMind
        )
    }
}
