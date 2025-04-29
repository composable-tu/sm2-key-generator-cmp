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

package org.lumina.sm2keygen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import sm2keygen.composeapp.generated.resources.*
import java.awt.Desktop
import java.net.URI

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun AboutDestination() {
    val scrollState = rememberScrollState()
    Scaffold(topBar = {
        TopAppBar(title = {
            Text(stringResource(Res.string.about))
        })
    }) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoCard(stringResource(Res.string.introduction), stringResource(Res.string.introduction_content))
                val githubLink = "https://github.com/LuminaPJ/sm2-key-generator"
                InfoCard(stringResource(Res.string.open_source_repo), githubLink, githubLink)
                val mulanPSLLink = "https://license.coscl.org.cn/MulanPSL2"
                InfoCard(
                    stringResource(Res.string.open_source_license),
                    stringResource(Res.string.open_source_license_content),
                    mulanPSLLink
                )
            }
        }
    }
}

/**
 * 信息卡片
 * @param title 标题
 * @param value 值
 */
@Composable
private fun InfoCard(title: String, value: String?, link: String? = null) {
    Card(
        modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ), onClick = {
            if (link != null) Desktop.getDesktop().browse(URI(link))
        }) {
        Column(
            modifier = Modifier.padding(16.dp, 12.dp, 16.dp, 12.dp).fillMaxWidth()
        ) {
            Text(
                text = title, style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = when {
                    value.isNullOrEmpty() -> ""
                    else -> value
                }, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}