package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.github.junfeng52.rotationdpsforgi.ui.prefab.MenuCardCharacter
import com.github.junfeng52.rotationdpsforgi.ui.prefab.MenuCardEquipo
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel

@Composable
fun Team() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState())
    ){
        MenuCardEquipo()
        MenuCardCharacter(0)
        MenuCardCharacter(1)
        MenuCardCharacter(2)
        MenuCardCharacter(3)
    }
}