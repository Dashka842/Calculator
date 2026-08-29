package com.example.myapplication

import android.graphics.Color

data class AppTheme(
    val id: String,
    val name: String,
    val isDark: Boolean,
    val backgroundColor: Int,
    val textColor: Int,
    val subTextColor: Int,
    val numBtnColor: Int,
    val numBtnTextColor: Int,
    val opBtnColor: Int,
    val opBtnTextColor: Int,
    val funcBtnColor: Int,
    val funcBtnTextColor: Int,
    val popupBgColor: Int,
    val popupBtnColor: Int,
    val popupBtnTextColor: Int
)

object ThemeManager {
    val themes = listOf(
        // ==========================================
        // === ТЁМНЫЕ ТЕМЫ ===
        // ==========================================
        AppTheme("dark_orange", "Классическая Оранжевая", true,
            Color.parseColor("#1E1E1E"), Color.parseColor("#FFFFFF"), Color.parseColor("#888888"),
            Color.parseColor("#333333"), Color.parseColor("#FFFFFF"), Color.parseColor("#FF9500"), Color.parseColor("#FFFFFF"),
            Color.parseColor("#505050"), Color.parseColor("#FFFFFF"), Color.parseColor("#2C2C2E"), Color.parseColor("#FF9500"), Color.parseColor("#FFFFFF")),

        AppTheme("dark_purple", "Неоновая Фиолетовая", true,
            Color.parseColor("#1A1025"), Color.parseColor("#FFFFFF"), Color.parseColor("#B39DDB"),
            Color.parseColor("#2D1B3D"), Color.parseColor("#FFFFFF"), Color.parseColor("#D946EF"), Color.parseColor("#FFFFFF"),
            Color.parseColor("#3B2550"), Color.parseColor("#FFFFFF"), Color.parseColor("#2A1A3A"), Color.parseColor("#D946EF"), Color.parseColor("#FFFFFF")),

        AppTheme("dark_cyber", "Киберпанк", true,
            Color.parseColor("#0D1117"), Color.parseColor("#E6EDF3"), Color.parseColor("#8B949E"),
            Color.parseColor("#161B22"), Color.parseColor("#E6EDF3"), Color.parseColor("#00F0FF"), Color.parseColor("#000000"),
            Color.parseColor("#21262D"), Color.parseColor("#E6EDF3"), Color.parseColor("#161B22"), Color.parseColor("#00F0FF"), Color.parseColor("#E6EDF3")),

        AppTheme("dark_forest", "Лесная Ночь", true,
            Color.parseColor("#121F15"), Color.parseColor("#E8F5E9"), Color.parseColor("#81C784"),
            Color.parseColor("#1E3322"), Color.parseColor("#E8F5E9"), Color.parseColor("#00E676"), Color.parseColor("#000000"),
            Color.parseColor("#2C4230"), Color.parseColor("#E8F5E9"), Color.parseColor("#1E3322"), Color.parseColor("#00E676"), Color.parseColor("#E8F5E9")),

        // --- НОВЫЕ ТЁМНЫЕ ---
        AppTheme("dark_synthwave", "Синтвейв", true,
            Color.parseColor("#120A21"), Color.parseColor("#FFFFFF"), Color.parseColor("#B388FF"),
            Color.parseColor("#2D1B4E"), Color.parseColor("#FFFFFF"), Color.parseColor("#FF007F"), Color.parseColor("#FFFFFF"),
            Color.parseColor("#1F1135"), Color.parseColor("#FFFFFF"), Color.parseColor("#1A0F30"), Color.parseColor("#FF007F"), Color.parseColor("#FFFFFF")),

        AppTheme("dark_midnight", "Полуночный Синий", true,
            Color.parseColor("#020617"), // Глубокий тёмно-синий фон (почти чёрный, но с синим отливом)
            Color.parseColor("#F8FAFC"), // Почти белый текст
            Color.parseColor("#94A3B8"), // Серо-голубой подтекст
            Color.parseColor("#1E293B"), // Синевато-серые кнопки цифр
            Color.parseColor("#F8FAFC"), // Текст цифр
            Color.parseColor("#3B82F6"), // ЯРКИЙ СИНИЙ для операторов (вместо янтарного)
            Color.parseColor("#FFFFFF"), // Текст операторов
            Color.parseColor("#334155"), // Кнопки функций (чуть светлее фона)
            Color.parseColor("#F8FAFC"), // Текст функций
            Color.parseColor("#0F172A"), // Фон попапа
            Color.parseColor("#3B82F6"), // Кнопки в попапе (синие)
            Color.parseColor("#FFFFFF")  // Текст в попапе
        ),

        // ==========================================
        // === СВЕТЛЫЕ ТЕМЫ ===
        // ==========================================
        AppTheme("light_clean", "Чистый Минимализм", false,
            Color.parseColor("#F5F5F7"), // Светло-серый фон
            Color.parseColor("#1C1C1E"), // Почти чёрный текст
            Color.parseColor("#8E8E93"), // Серый подтекст
            Color.parseColor("#FFFFFF"), // Белые кнопки цифр
            Color.parseColor("#1C1C1E"), // Тёмный текст цифр
            Color.parseColor("#007AFF"), // ЯРКИЙ СИНИЙ для операторов
            Color.parseColor("#FFFFFF"), // Белый текст операторов
            Color.parseColor("#E5E5EA"), // Светло-серые кнопки функций
            Color.parseColor("#1C1C1E"), // Тёмный текст функций
            Color.parseColor("#FFFFFF"), // Фон попапа белый
            Color.parseColor("#007AFF"), // Синие кнопки в попапе
            Color.parseColor("#1C1C1E")), // Тёмный текст в попапе

        AppTheme("light_peach", "Персиковый Закат", false,
            Color.parseColor("#FFF5F2"), // Очень светлый персиковый фон
            Color.parseColor("#3E2723"), // Тёмно-коричневый текст
            Color.parseColor("#8D6E63"), // Коричневый подтекст
            Color.parseColor("#FFFFFF"), // Белые кнопки цифр
            Color.parseColor("#3E2723"), // Тёмный текст цифр
            Color.parseColor("#FF7043"), // Тёплый оранжевый для операторов
            Color.parseColor("#FFFFFF"), // Белый текст операторов
            Color.parseColor("#FFE0D6"), // Светло-персиковые кнопки функций
            Color.parseColor("#3E2723"), // Тёмный текст функций
            Color.parseColor("#FFFFFF"), // Фон попапа белый
            Color.parseColor("#FF7043"), // Оранжевые кнопки в попапе
            Color.parseColor("#3E2723")), // Тёмный текст в попапе

        AppTheme("light_mint", "Мятный Бриз", false,
            Color.parseColor("#E8F5E9"), // Очень светлый мятный фон
            Color.parseColor("#1B5E20"), // Тёмно-зелёный текст
            Color.parseColor("#4CAF50"), // Зелёный подтекст
            Color.parseColor("#FFFFFF"), // Белые кнопки цифр
            Color.parseColor("#1B5E20"), // Тёмный текст цифр
            Color.parseColor("#00C853"), // ЯРКИЙ ЗЕЛЁНЫЙ для операторов
            Color.parseColor("#FFFFFF"), // Белый текст операторов
            Color.parseColor("#C8E6C9"), // Светло-мятные кнопки функций
            Color.parseColor("#1B5E20"), // Тёмный текст функций
            Color.parseColor("#FFFFFF"), // Фон попапа белый
            Color.parseColor("#00C853"), // Зелёные кнопки в попапе
            Color.parseColor("#1B5E20")), // Тёмный текст в попапе

        AppTheme("light_lavender", "Лавандовый Сон", false,
            Color.parseColor("#F3E5F5"), // Очень светлый лавандовый фон
            Color.parseColor("#4A148C"), // Тёмно-фиолетовый текст
            Color.parseColor("#7B1FA2"), // Фиолетовый подтекст
            Color.parseColor("#FFFFFF"), // Белые кнопки цифр
            Color.parseColor("#4A148C"), // Тёмный текст цифр
            Color.parseColor("#AA00FF"), // ЯРКИЙ ФИОЛЕТОВЫЙ для операторов
            Color.parseColor("#FFFFFF"), // Белый текст операторов
            Color.parseColor("#E1BEE7"), // Светло-лавандовые кнопки функций
            Color.parseColor("#4A148C"), // Тёмный текст функций
            Color.parseColor("#FFFFFF"), // Фон попапа белый
            Color.parseColor("#AA00FF"), // Фиолетовые кнопки в попапе
            Color.parseColor("#4A148C")), // Тёмный текст в попапе

        AppTheme("light_vanilla", "Ванильный Крем", false,
            Color.parseColor("#FFF8E1"), // Очень светлый кремовый фон
            Color.parseColor("#5D4037"), // Тёмно-коричневый текст
            Color.parseColor("#8D6E63"), // Коричневый подтекст
            Color.parseColor("#FFFFFF"), // Белые кнопки цифр
            Color.parseColor("#5D4037"), // Тёмный текст цифр
            Color.parseColor("#FF9800"), // ЯРКИЙ ОРАНЖЕВЫЙ для операторов
            Color.parseColor("#FFFFFF"), // Белый текст операторов
            Color.parseColor("#FFECB3"), // Светло-кремовые кнопки функций
            Color.parseColor("#5D4037"), // Тёмный текст функций
            Color.parseColor("#FFFFFF"), // Фон попапа белый
            Color.parseColor("#FF9800"), // Оранжевые кнопки в попапе
            Color.parseColor("#5D4037")), // Тёмный текст в попапе

        AppTheme("light_arctic", "Арктический Лёд", false,
            Color.parseColor("#E3F2FD"), // Очень светлый голубой фон
            Color.parseColor("#0D47A1"), // Тёмно-синий текст
            Color.parseColor("#42A5F5"), // Голубой подтекст
            Color.parseColor("#FFFFFF"), // Белые кнопки цифр
            Color.parseColor("#0D47A1"), // Тёмный текст цифр
            Color.parseColor("#2979FF"), // ЯРКИЙ СИНИЙ для операторов
            Color.parseColor("#FFFFFF"), // Белый текст операторов
            Color.parseColor("#BBDEFB"), // Светло-голубые кнопки функций
            Color.parseColor("#0D47A1"), // Тёмный текст функций
            Color.parseColor("#FFFFFF"), // Фон попапа белый
            Color.parseColor("#2979FF"), // Синие кнопки в попапе
            Color.parseColor("#0D47A1")) // Тёмный текст в попапе
        )

    fun getThemeById(id: String): AppTheme = themes.find { it.id == id } ?: themes[0]
}