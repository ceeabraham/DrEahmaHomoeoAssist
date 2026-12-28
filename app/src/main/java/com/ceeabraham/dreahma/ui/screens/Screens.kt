package com.ceeabraham.dreahma.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ceeabraham.dreahma.R
import com.ceeabraham.dreahma.ui.viewmodel.PatientViewModel

@Composable
fun SplashScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_cherry),
            contentDescription = stringResource(R.string.cherry_brand),
            modifier = Modifier.size(96.dp),
            tint = Color.Unspecified
        )
        Text(
            text = stringResource(R.string.cherry_brand),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = stringResource(R.string.app_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun NewCaseScreen(viewModel: PatientViewModel) {
    val patients by viewModel.patients.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()
    var name by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(stringResource(R.string.new_case_name_hint)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        error?.let { message ->
            Text(text = message, color = MaterialTheme.colorScheme.error)
        }
        Button(
            onClick = { viewModel.addPatient(name) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.save_draft))
        }
        Text(stringResource(R.string.saved_patients, patients.size))
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Text(
                text = stringResource(R.string.phase_two_placeholder),
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
fun PlaceholderScreen(title: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(text = title, style = MaterialTheme.typography.titleLarge)
                Text(
                    text = description,
                    modifier = Modifier.padding(top = 8.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
fun FollowUpsScreen() {
    PlaceholderScreen(
        title = stringResource(R.string.nav_follow_ups),
        description = stringResource(R.string.follow_ups_placeholder)
    )
}

@Composable
fun RepertoryScreen() {
    PlaceholderScreen(
        title = stringResource(R.string.nav_repertory),
        description = stringResource(R.string.repertory_placeholder)
    )
}

@Composable
fun AskDrEahmaScreen() {
    PlaceholderScreen(
        title = stringResource(R.string.nav_ask_dr_eahma),
        description = stringResource(R.string.ask_dr_eahma_placeholder)
    )
}

@Composable
fun ReportsScreen() {
    PlaceholderScreen(
        title = stringResource(R.string.nav_reports),
        description = stringResource(R.string.reports_placeholder)
    )
}
