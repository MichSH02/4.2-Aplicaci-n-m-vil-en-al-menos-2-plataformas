package edu.itvo.kmp1.shared.presentation.screen.customer

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.kmp1.shared.presentation.effect.customer.CreateCustomerUiEffect
import edu.itvo.kmp1.shared.presentation.event.customer.CreateCustomerUiEvent
import edu.itvo.kmp1.shared.presentation.viewmodel.customer.CreateCustomerViewModel // Asumiendo que existe el efecto
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateCustomerScreen(
    onNavigateBack: () -> Unit,
    // Eliminamos hiltViewModel(). El ViewModel vendrá de Koin o del Navigator
    viewModel: CreateCustomerViewModel
) {
    // Usamos collectAsState() o collectAsStateWithLifecycle()
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                is CreateCustomerUiEffect.ShowSuccess -> {
                    snackbarHostState.showSnackbar(effect.message)
                }
                is CreateCustomerUiEffect.ShowError -> {
                    snackbarHostState.showSnackbar(effect.message)
                }
                is CreateCustomerUiEffect.NavigateBack -> {
                    onNavigateBack()
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Create Customer") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Reutilizamos el mismo patrón para todos los campos
            CustomTextField(
                value = state.code,
                label = "Code",
                onValueChange = { viewModel.onEvent(CreateCustomerUiEvent.CodeChanged(it)) }
            )

            CustomTextField(
                value = state.name,
                label = "Name",
                onValueChange = { viewModel.onEvent(CreateCustomerUiEvent.NameChanged(it)) }
            )

            CustomTextField(
                value = state.phone,
                label = "Phone",
                onValueChange = { viewModel.onEvent(CreateCustomerUiEvent.PhoneChanged(it)) }
            )

            CustomTextField(
                value = state.email,
                label = "Email",
                onValueChange = { viewModel.onEvent(CreateCustomerUiEvent.EmailChanged(it)) }
            )

            CustomTextField(
                value = state.address,
                label = "Address",
                onValueChange = { viewModel.onEvent(CreateCustomerUiEvent.AddressChanged(it)) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(androidx.compose.ui.Alignment.CenterHorizontally))
            } else {
                Button(
                    onClick = { viewModel.onEvent(CreateCustomerUiEvent.SaveClicked) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save Customer")
                }
            }

            // Mostramos el error si el validador encontró algo
            state.errorMessage?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}

// Un pequeño componente reutilizable para limpiar el código
@Composable
fun CustomTextField(value: String, label: String, onValueChange: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
    )
    Spacer(modifier = Modifier.height(8.dp))
}