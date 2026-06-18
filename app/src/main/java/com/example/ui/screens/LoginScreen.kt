package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.MainViewModel
import com.example.ui.Screen
import com.example.ui.theme.*

@Composable
fun LoginSignupScreen(viewModel: MainViewModel) {
    var isSignUp by remember { mutableStateOf(false) }
    var showGoogleDialog by remember { mutableStateOf(false) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var nameError by remember { mutableStateOf<String?>(null) }
    
    val keyboardController = LocalSoftwareKeyboardController.current

    fun validate(): Boolean {
        var isValid = true
        emailError = null
        passwordError = null
        nameError = null

        if (email.isBlank()) {
            emailError = "Email is required"
            isValid = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailError = "Enter a valid email address"
            isValid = false
        }

        if (password.length < 6) {
            passwordError = "Password must be at least 6 characters"
            isValid = false
        }

        if (isSignUp && name.isBlank()) {
            nameError = "Name is required for registering"
            isValid = false
        }

        return isValid
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(SlateBackground, SupportContainer.copy(alpha = 0.4f))
                )
            )
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Upper Logo element
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(DeepNavy),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = "AI Income OS Logo",
                tint = SuccessFixed,
                modifier = Modifier.size(36.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "AI INCOME OS",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Black,
            color = DeepNavy,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isSignUp) "Create your account" else "Sign in to your account",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = DeepNavy,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Join over 25,000+ professionals maximizing secondary income across Nigeria, Ghana, and the ECOWAS region.",
            style = MaterialTheme.typography.bodyMedium,
            color = NeutralGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Card enclosing Auth details
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Segmented Control (Sign In vs Register Tabs)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(SlateBackground)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    val activeBg = Color.White
                    val activeTxt = DeepNavy
                    val inactiveBg = Color.Transparent
                    val inactiveTxt = NeutralGray

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (!isSignUp) activeBg else inactiveBg)
                            .clickable {
                                isSignUp = false
                                emailError = null
                                passwordError = null
                                nameError = null
                            }
                            .padding(vertical = 10.dp)
                            .testTag("signin_tab"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Sign In",
                            color = if (!isSignUp) activeTxt else inactiveTxt,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isSignUp) activeBg else inactiveBg)
                            .clickable {
                                isSignUp = true
                                emailError = null
                                passwordError = null
                                nameError = null
                            }
                            .padding(vertical = 10.dp)
                            .testTag("signup_tab"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Register",
                            color = if (isSignUp) activeTxt else inactiveTxt,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Name field (Sign Up only)
                AnimatedVisibility(
                    visible = isSignUp,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Column {
                        Text(
                            text = "Full Name",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = DeepNavy,
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it; nameError = null },
                            placeholder = { Text("E.g. Olabode Alao") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("name_input"),
                            singleLine = true,
                            isError = nameError != null,
                            leadingIcon = {
                                Icon(Icons.Default.Person, contentDescription = null, tint = NeutralGray)
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PrecisionBlue,
                                unfocusedBorderColor = SoftGrayBorder
                            ),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Text,
                                imeAction = ImeAction.Next
                            )
                        )
                        if (nameError != null) {
                            Text(
                                text = nameError!!,
                                color = ErrorTextOnContainer,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(top = 4.dp, start = 4.dp)
                            )
                        }
                    }
                }

                // Email field
                Column {
                    Text(
                        text = "Email Address",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it; emailError = null },
                        placeholder = { Text("you@example.com") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("email_input"),
                        singleLine = true,
                        isError = emailError != null,
                        leadingIcon = {
                            Icon(Icons.Default.Email, contentDescription = null, tint = NeutralGray)
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrecisionBlue,
                            unfocusedBorderColor = SoftGrayBorder
                        ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        )
                    )
                    if (emailError != null) {
                        Text(
                            text = emailError!!,
                            color = ErrorTextOnContainer,
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(top = 4.dp, start = 4.dp)
                        )
                    }
                }

                // Password field
                Column {
                    Text(
                        text = "Password",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it; passwordError = null },
                        placeholder = { Text("••••••••") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("password_input"),
                        singleLine = true,
                        isError = passwordError != null,
                        leadingIcon = {
                            Icon(Icons.Default.Lock, contentDescription = null, tint = NeutralGray)
                        },
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = if (passwordVisible) "Hide password" else "Show password",
                                    tint = NeutralGray
                                )
                            }
                        },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrecisionBlue,
                            unfocusedBorderColor = SoftGrayBorder
                        ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                keyboardController?.hide()
                                if (validate()) {
                                    viewModel.login(email, name)
                                }
                            }
                        )
                    )
                    if (passwordError != null) {
                        Text(
                            text = passwordError!!,
                            color = ErrorTextOnContainer,
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(top = 4.dp, start = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Submit Button
                Button(
                    onClick = {
                        keyboardController?.hide()
                        if (validate()) {
                            viewModel.login(email, name)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("auth_submit_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = DeepNavy),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = if (isSignUp) "REGISTER & ACCESS OS" else "SECURE SIGN IN",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                }

                // OR Divider
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.weight(1f).height(1.dp).background(SoftGrayBorder))
                    Text(
                        text = "OR",
                        modifier = Modifier.padding(horizontal = 12.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = NeutralGray,
                        fontWeight = FontWeight.Black
                    )
                    Box(modifier = Modifier.weight(1f).height(1.dp).background(SoftGrayBorder))
                }

                // Google Single Sign-On (SSO) Button
                OutlinedButton(
                    onClick = {
                        showGoogleDialog = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("google_signin_button"),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.5.dp, SoftGrayBorder),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = DeepNavy)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Custom Google G logo represented elegantly
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "G",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = PrecisionBlue
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (isSignUp) "SIGN UP WITH GOOGLE" else "SIGN IN WITH GOOGLE",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = DeepNavy
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Guest info
        Text(
            text = "By signing in, you agree to our Terms of Service & Privacy Shield Guidelines.",
            style = MaterialTheme.typography.labelSmall,
            color = NeutralGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
    }

    // Google SSO Accounts Chooser Dialog
    if (showGoogleDialog) {
        var customEmail by remember { mutableStateOf("") }
        var customName by remember { mutableStateOf("") }
        var isCustomSelected by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { showGoogleDialog = false },
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(SlateBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "G",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = PrecisionBlue
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Choose an account",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "to continue to AI Income OS",
                        style = MaterialTheme.typography.bodySmall,
                        color = NeutralGray,
                        textAlign = TextAlign.Center
                    )
                }
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (!isCustomSelected) {
                        // Account option 1: metadata user email
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    showGoogleDialog = false
                                    viewModel.login("declareonline@gmail.com", "Google User")
                                }
                                .testTag("google_meta_account_card"),
                            colors = CardDefaults.cardColors(containerColor = SlateBackground)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(PrecisionBlue),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("D", color = Color.White, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text("declareonline@gmail.com", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                                    Text("Google Profile Account", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                                }
                            }
                        }

                        // Account option 2: another preset account for local region
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    showGoogleDialog = false
                                    viewModel.login("bode.alao@gmail.com", "Olabode Alao")
                                }
                                .testTag("google_bode_account_card"),
                            colors = CardDefaults.cardColors(containerColor = SlateBackground)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(SuccessGreen),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("O", color = Color.White, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text("bode.alao@gmail.com", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                                    Text("Olabode Alao", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                                }
                            }
                        }

                        // Use another account button
                        TextButton(
                            onClick = { isCustomSelected = true },
                            modifier = Modifier.align(Alignment.CenterHorizontally).testTag("google_custom_opt_btn")
                        ) {
                            Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Use another Google Account", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        // Custom Email Form
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = customName,
                                onValueChange = { customName = it },
                                label = { Text("Google Profile Name") },
                                modifier = Modifier.fillMaxWidth().testTag("google_custom_name"),
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PrecisionBlue)
                            )
                            OutlinedTextField(
                                value = customEmail,
                                onValueChange = { customEmail = it },
                                label = { Text("Google Email Address") },
                                modifier = Modifier.fillMaxWidth().testTag("google_custom_email"),
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PrecisionBlue)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                if (isCustomSelected) {
                    Button(
                        onClick = {
                            if (customEmail.isNotBlank() && android.util.Patterns.EMAIL_ADDRESS.matcher(customEmail).matches()) {
                                showGoogleDialog = false
                                viewModel.login(customEmail, if (customName.isNotBlank()) customName else "Google User")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PrecisionBlue),
                        modifier = Modifier.testTag("google_confirm_custom")
                    ) {
                        Text("SIGN IN", fontWeight = FontWeight.Bold)
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { showGoogleDialog = false }, modifier = Modifier.testTag("google_dismiss_btn")) {
                    Text("CANCEL", color = NeutralGray, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}
