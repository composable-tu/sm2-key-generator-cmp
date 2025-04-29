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

package org.lumina.sm2keygen.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tencent.kona.KonaProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.security.Key
import java.security.KeyPairGenerator
import java.security.Security
import java.util.*


// desktopMain模块
class HomeViewModel : ViewModel(), SM2KeyViewModel {
    init {
        Security.addProvider(KonaProvider())
    }

    private val _publicKey = MutableStateFlow<String?>(null)
    private val _privateKey = MutableStateFlow<String?>(null)
    private val _isLoading = MutableStateFlow(false)

    override val publicKey: StateFlow<String?> = _publicKey
    override val privateKey: StateFlow<String?> = _privateKey
    override val isLoading: StateFlow<Boolean> = _isLoading

    @OptIn(ExperimentalStdlibApi::class)
    override fun generateKeys() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _isLoading.value = true
                val keyPairGenerator = KeyPairGenerator.getInstance("SM2", KonaProvider.NAME)
                val keyPair = keyPairGenerator.generateKeyPair()
                val publicKey = keyPair.public
                val privateKey = keyPair.private
                _publicKey.value = encodeSM2Key(publicKey)
                _privateKey.value = encodeSM2Key(privateKey)
            } catch (e: Exception) {
                e.printStackTrace()
                _publicKey.value = "error"
                _privateKey.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }
}

fun encodeSM2Key(key: Key): String {
    return Base64.getEncoder().encodeToString(key.encoded)
}
