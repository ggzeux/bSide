package com.music.bitchord

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

/**
 * The four bSide launcher icon choices. Each is an activity-alias in the manifest;
 * exactly one is enabled at a time.
 */
enum class AppIcon(val alias: String, val iconRes: Int, val labelRes: Int, val previewRes: Int = iconRes) {
    LiquidGlass("LauncherGlassLight", R.mipmap.bside_liquid_glass, R.string.app_icon_liquid_glass),
    LiquidGlassDark("LauncherGlassDark", R.mipmap.bside_liquid_glass_dark, R.string.app_icon_liquid_glass_dark),
    LiquidGlassClear("LauncherGlassClear", R.mipmap.bside_liquid_glass_clear, R.string.app_icon_liquid_glass_clear),
    LiquidGlassClearDark("LauncherGlassClearDark", R.mipmap.bside_liquid_glass_clear_dark, R.string.app_icon_liquid_glass_clear_dark);

    private fun component(context: Context) =
        ComponentName(context.packageName, "com.music.bitchord.$alias")

    companion object {
        fun current(context: Context): AppIcon {
            val pm = context.packageManager
            return entries.firstOrNull {
                pm.getComponentEnabledSetting(it.component(context)) ==
                    PackageManager.COMPONENT_ENABLED_STATE_ENABLED
            } ?: LiquidGlass
        }

        /** Enables the new icon before disabling the rest so there is never a moment with no launcher entry. */
        fun apply(context: Context, icon: AppIcon) {
            val pm = context.packageManager
            pm.setComponentEnabledSetting(
                icon.component(context),
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                PackageManager.DONT_KILL_APP,
            )
            entries.filter { it != icon }.forEach {
                pm.setComponentEnabledSetting(
                    it.component(context),
                    PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                    PackageManager.DONT_KILL_APP,
                )
            }
        }
    }
}
