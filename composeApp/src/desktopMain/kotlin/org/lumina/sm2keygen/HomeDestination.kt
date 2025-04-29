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

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.lumina.sm2keygen.data.HomeViewModel
import sm2keygen.composeapp.generated.resources.*

/**
 * 主页
 * @param viewModel 视图模型
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun HomeDestination(viewModel: HomeViewModel) {
    val publicKey by viewModel.publicKey.collectAsState()
    val privateKey by viewModel.privateKey.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val scrollState = rememberScrollState()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(topBar = {
        TopAppBar(title = {
            Text(stringResource(Res.string.app_name))
        })
    }) { innerPadding ->
        val clipboardManager = LocalClipboardManager.current
        Box(modifier = Modifier.padding(innerPadding)) {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KeyCard(title = stringResource(Res.string.public_key), value = publicKey)
                KeyCard(title = stringResource(Res.string.private_key), value = privateKey)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FilledTonalButton(
                        onClick = { viewModel.generateKeys() },
                        enabled = !isLoading,
                    ) {
                        Text(stringResource(Res.string.generate))
                    }
                    val scope = rememberCoroutineScope()
                    val copySuccessInfo = stringResource(Res.string.copy_success)
                    val copyErrorInfo = stringResource(Res.string.copy_error)
                    Button(
                        onClick = {
                            if (publicKey != null && privateKey != null) {
                                scope.launch {
                                    try {
                                        clipboardManager.setText(
                                            AnnotatedString(
                                                "publicKey: \"$publicKey\"\nprivateKey: \"$privateKey\"".trimIndent()
                                            )
                                        )
                                        snackbarHostState.showSnackbar(copySuccessInfo)
                                    } catch (_: Exception) {
                                        snackbarHostState.showSnackbar(copyErrorInfo)
                                    }
                                }
                            }
                        },
                        enabled = !isLoading && publicKey != null && privateKey != null,
                    ) {
                        Text(stringResource(Res.string.copy))
                    }
                }
            }
            SnackbarHost(
                hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}

/**
 * 密钥卡片
 * @param title 标题
 * @param value 值
 */
@Composable
private fun KeyCard(title: String, value: String?) {
    Card(
        modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp, 12.dp, 16.dp, 12.dp).fillMaxWidth()
        ) {
            Text(
                text = title, style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = when {
                    value.isNullOrEmpty() -> stringResource(Res.string.gen_waiting)
                    value == "error" -> stringResource(Res.string.gen_error)
                    else -> value
                }, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}