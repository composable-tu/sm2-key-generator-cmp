/**
 * Copyright (c) 2025 LuminaPJ
 * SM2 Key Generator is licensed under Mulan PSL v2.
 * You can use this software according to the terms and conditions of the Mulan PSL v2.
 * You may obtain a copy of Mulan PSL v2 at:
 *          http://license.coscl.org.cn/MulanPSL2
 * THIS SOFTWARE IS PROVIDED ON AN "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 * EITHER EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO NON-INFRINGEMENT,
 * MERCHANTABILITY OR FIT FOR A PARTICULAR PURPOSE.
 * See the Mulan PSL v2 for more details.
 */

package org.lumina.sm2keygen.utils

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.ui.graphics.vector.ImageVector
import org.jetbrains.compose.resources.StringResource
import sm2keygen.composeapp.generated.resources.Res
import sm2keygen.composeapp.generated.resources.about
import sm2keygen.composeapp.generated.resources.home


enum class AppDestinations(
    @StringRes val label: StringResource, val icon: ImageVector, @StringRes val contentDescription: StringResource
) {
    HOME(Res.string.home, Icons.Outlined.Home, Res.string.home), ABOUT(
        Res.string.about, Icons.Outlined.Info, Res.string.about
    )
}