package com.cumplewii.app.feature.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Login
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cumplewii.app.R
import com.cumplewii.app.feature.player.CumpleWiiUiState
import com.cumplewii.app.ui.components.GlassCard
import com.cumplewii.app.ui.components.GoldPill
import com.cumplewii.app.ui.components.WiField
import com.cumplewii.app.ui.components.WiGoldButton
import com.cumplewii.app.ui.theme.WiiDisplayFontFamily
import com.cumplewii.app.ui.theme.WiCss
import com.cumplewii.app.ui.theme.WiText

private enum class AuthMode { Login, Register, Recover }

private fun cleanEmail(value: String): String =
    value.lowercase().filter { it.isLetterOrDigit() || it in "@._+-" }.take(120)

private fun cleanUser(value: String): String =
    value.lowercase().filter { it.isLetterOrDigit() || it == '_' || it == '-' }.take(32)

private fun cleanName(value: String): String =
    value.filter { it.isLetter() || it.isWhitespace() || it == '-' }.replace(Regex("\\s+"), " ").take(60)

private fun cleanLoginId(value: String): String =
    value.lowercase().filter { it.isLetterOrDigit() || it in "@._+-" }.take(120)

@Composable
internal fun AuthShell(
    state: CumpleWiiUiState,
    onLogin: (String, String) -> Unit,
    onRegister: (String, String, String, String, String, String, String) -> Unit,
    onRecover: (String) -> Unit,
    onGoogleClick: () -> Unit,
    onCompleteGoogle: (String, String) -> Unit,
) {
    var mode by remember { mutableStateOf(AuthMode.Login) }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(start = 20.dp, top = 26.dp, end = 20.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item { AuthBrandCard() }
        item {
            if (state.googlePending) {
                GoogleCompleteCard(state.authLoading, state.googleEmail, onCompleteGoogle)
            } else {
                when (mode) {
                    AuthMode.Login -> LoginCard(state.authLoading, onLogin, onGoogleClick, onRegisterClick = { mode = AuthMode.Register }, onRecoverClick = { mode = AuthMode.Recover })
                    AuthMode.Register -> RegisterCard(state.authLoading, onRegister, onGoogleClick, onLoginClick = { mode = AuthMode.Login })
                    AuthMode.Recover -> RecoverCard(state.authLoading, onRecover, onBack = { mode = AuthMode.Login })
                }
            }
        }
        item {
            Text(
                "Hecho para recordar con cariño",
                style = WiText.tiny.copy(color = WiCss.text300),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
            )
        }
    }
}

@Composable
private fun AuthBrandCard() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(94.dp)
                .shadow(12.dp, CircleShape, ambientColor = WiCss.gold.copy(alpha = 0.18f), spotColor = WiCss.gold.copy(alpha = 0.26f))
                .clip(CircleShape)
                .background(WiCss.white)
                .border(2.dp, WiCss.gold, CircleShape)
                .padding(4.dp),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painterResource(R.drawable.login_jubilee),
                contentDescription = "CumpleWii",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(CircleShape),
            )
        }
        Text(
            "CumpleWii",
            style = WiText.display.copy(fontSize = 31.sp, fontFamily = WiiDisplayFontFamily, color = WiCss.primary),
            modifier = Modifier.padding(top = 16.dp),
            textAlign = TextAlign.Center,
        )
        Text(
            "Nunca olvides un cumple",
            style = WiText.body.copy(color = WiCss.text500, fontSize = 16.sp, fontWeight = FontWeight.Medium),
            modifier = Modifier.padding(top = 4.dp),
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun GoogleButton(text: String, loading: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        enabled = !loading,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = WiCss.white.copy(alpha = 0.92f),
            contentColor = WiCss.text700,
            disabledContainerColor = WiCss.white.copy(alpha = 0.54f),
            disabledContentColor = WiCss.text300,
        ),
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.2.dp, WiCss.grayLight.copy(alpha = 0.72f)),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 13.dp),
    ) {
        if (loading) {
            CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp, color = WiCss.secondary)
        } else {
            Image(painterResource(R.drawable.ic_google_logo), contentDescription = null, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.width(10.dp))
        Text(text, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
    }
}

@Composable
private fun PasswordEye(visible: Boolean, onToggle: () -> Unit) {
    IconButton(onClick = onToggle) {
        Icon(
            if (visible) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
            contentDescription = if (visible) "Ocultar contraseña" else "Ver contraseña",
            tint = WiCss.secondary,
            modifier = Modifier.size(20.dp),
        )
    }
}

@Composable
private fun LoginCard(loading: Boolean, onLogin: (String, String) -> Unit, onGoogleClick: () -> Unit, onRegisterClick: () -> Unit, onRecoverClick: () -> Unit) {
    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var showPass by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(28.dp, RoundedCornerShape(12.dp), ambientColor = WiCss.gold.copy(alpha = 0.06f), spotColor = WiCss.gold.copy(alpha = 0.12f)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = WiCss.bgSoft.copy(alpha = 0.74f)),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.95f)),
    ) {
        Column(Modifier.padding(horizontal = 24.dp, vertical = 26.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Bienvenido", style = WiText.h2.copy(fontSize = 21.sp), modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Text(
                "Entra para sincronizar tus cumpleaños y recordatorios.",
                style = WiText.body.copy(fontSize = 14.sp, lineHeight = 20.sp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                textAlign = TextAlign.Center,
            )
            TrustStrip(Modifier.padding(top = 22.dp))
            GoogleButton("Continuar con Google", loading, onGoogleClick, Modifier.fillMaxWidth().padding(top = 24.dp))
            DividerLabel("o usa tu email")
            AuthInput(
                label = "Email o usuario",
                value = user,
                onValueChange = { user = cleanLoginId(it) },
                placeholder = "ejemplo@email.com",
                leadingIcon = Icons.Rounded.Mail,
            )
            AuthInput(
                label = "Contraseña",
                value = pass,
                onValueChange = { pass = it },
                placeholder = "Tu contraseña",
                leadingIcon = Icons.Rounded.Lock,
                trailingIcon = { PasswordEye(showPass) { showPass = !showPass } },
                visualTransformation = if (showPass) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier.padding(top = 12.dp),
            )
            WiGoldButton("Entrar", { onLogin(user, pass) }, Modifier.fillMaxWidth().padding(top = 26.dp), null, loading)
            TextButton(onClick = onRecoverClick, modifier = Modifier.padding(top = 14.dp)) {
                Text("Olvidé mi contraseña", color = WiCss.primary, fontWeight = FontWeight.SemiBold)
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("¿No tienes cuenta?", style = WiText.small)
                TextButton(onClick = onRegisterClick, contentPadding = PaddingValues(horizontal = 4.dp)) {
                    Text("Crear cuenta", color = WiCss.primary, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun TrustStrip(modifier: Modifier = Modifier) {
    TrustPill(modifier = modifier.fillMaxWidth())
}

@Composable
private fun TrustPill(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(WiCss.surfaceHigh.copy(alpha = 0.82f))
            .border(1.dp, WiCss.goldSoft.copy(alpha = 0.62f), RoundedCornerShape(999.dp))
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly,
    ) {
        TrustItem(Icons.Rounded.Cake, "Gestiona tus cumpleaños")
        TrustItem(Icons.Rounded.CalendarMonth, "Fechas")
        TrustItem(Icons.Rounded.Security, "100% privado")
    }
}

@Composable
private fun TrustItem(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
        Icon(icon, contentDescription = null, tint = WiCss.secondary, modifier = Modifier.size(15.dp))
        Spacer(Modifier.width(5.dp))
        Text(text, style = WiText.tiny.copy(color = WiCss.text500, fontWeight = FontWeight.Bold, fontSize = 10.sp), maxLines = 1)
    }
}

@Composable
private fun DividerLabel(text: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.weight(1f).height(1.dp).background(WiCss.grayLight.copy(alpha = 0.45f)))
        Text(text, style = WiText.tiny.copy(fontWeight = FontWeight.Bold), modifier = Modifier.padding(horizontal = 12.dp))
        Box(Modifier.weight(1f).height(1.dp).background(WiCss.grayLight.copy(alpha = 0.45f)))
    }
}

@Composable
private fun AuthInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
    trailingIcon: (@Composable () -> Unit)? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
) {
    Column(modifier.fillMaxWidth()) {
        Text(
            label,
            style = WiText.label.copy(color = WiCss.text500, letterSpacing = 0.sp),
            modifier = Modifier.padding(start = 4.dp, bottom = 7.dp),
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = WiCss.text300.copy(alpha = 0.72f)) },
            leadingIcon = { Icon(leadingIcon, contentDescription = null, tint = WiCss.text500, modifier = Modifier.size(22.dp)) },
            trailingIcon = trailingIcon,
            visualTransformation = visualTransformation,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = WiCss.primary,
                unfocusedBorderColor = WiCss.secondary.copy(alpha = 0.35f),
                focusedContainerColor = Color(0xFFFFFEF5),
                unfocusedContainerColor = Color(0xFFFFFEF5),
                cursorColor = WiCss.primary,
                focusedTextColor = WiCss.text700,
                unfocusedTextColor = WiCss.text700,
            ),
        )
    }
}

@Composable
private fun RegisterCard(loading: Boolean, onRegister: (String, String, String, String, String, String, String) -> Unit, onGoogleClick: () -> Unit, onLoginClick: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    var email by remember { mutableStateOf("") }
    var usuario by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var pass2 by remember { mutableStateOf("") }
    var accepted by remember { mutableStateOf(false) }
    var showPass by remember { mutableStateOf(false) }
    var showPass2 by remember { mutableStateOf(false) }
    GlassCard(Modifier.fillMaxWidth()) {
        Text("Registro", style = WiText.h2)
        GoogleButton("Registrarme con Google", loading, onGoogleClick, Modifier.fillMaxWidth().padding(top = 12.dp))
        Text("o crea tu acceso con email", style = WiText.tiny, modifier = Modifier.fillMaxWidth().padding(top = 12.dp), textAlign = TextAlign.Center)
        WiField(email, { email = cleanEmail(it) }, "Email", leadingIcon = Icons.Rounded.Mail, modifier = Modifier.padding(top = 12.dp))
        WiField(usuario, { usuario = cleanUser(it) }, "Usuario", leadingIcon = Icons.Rounded.Person, modifier = Modifier.padding(top = 10.dp))
        WiField(nombre, { nombre = cleanName(it) }, "Nombre", leadingIcon = Icons.Rounded.Person, modifier = Modifier.padding(top = 10.dp))
        WiField(apellidos, { apellidos = cleanName(it) }, "Apellidos", leadingIcon = Icons.Rounded.AccountCircle, modifier = Modifier.padding(top = 10.dp))
        WiField(
            pass,
            { pass = it },
            "Contraseña",
            visualTransformation = if (showPass) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = { PasswordEye(showPass) { showPass = !showPass } },
            leadingIcon = Icons.Rounded.Lock,
            modifier = Modifier.padding(top = 10.dp),
        )
        WiField(
            pass2,
            { pass2 = it },
            "Confirmar contraseña",
            visualTransformation = if (showPass2) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = { PasswordEye(showPass2) { showPass2 = !showPass2 } },
            leadingIcon = Icons.Rounded.Lock,
            modifier = Modifier.padding(top = 10.dp),
        )
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 10.dp)) {
            Checkbox(checked = accepted, onCheckedChange = { accepted = it })
            Text("Acepto los ", style = WiText.small)
            Text(
                "términos y condiciones",
                style = WiText.small.copy(color = WiCss.primary, fontWeight = FontWeight.Bold),
                modifier = Modifier.clickable { uriHandler.openUri("https://cumplewii.web.app/terminos") },
            )
        }
        WiGoldButton(
            "Crear cuenta",
            { if (accepted && pass == pass2) onRegister(email, usuario, nombre, apellidos, "", "masculino", pass) },
            Modifier.fillMaxWidth().padding(top = 16.dp),
            Icons.Rounded.Person,
            loading,
        )
        TextButton(onClick = onLoginClick, modifier = Modifier.fillMaxWidth()) { Text("Ya tengo cuenta", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center) }
    }
}

@Composable
private fun GoogleCompleteCard(
    loading: Boolean,
    email: String,
    onComplete: (String, String) -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    var usuario by remember { mutableStateOf("") }
    var accepted by remember { mutableStateOf(false) }
    GlassCard(Modifier.fillMaxWidth(), intensity = 0.72f) {
        GoldPill("Google conectado")
        Text("Excelente, casi listo", style = WiText.h2, modifier = Modifier.padding(top = 10.dp))
        Text(email.ifBlank { "Completa tu cuenta de Google" }, style = WiText.body, modifier = Modifier.padding(top = 6.dp))
        Text("Elige tu usuario y acepta los términos para guardar tu perfil.", style = WiText.small, modifier = Modifier.padding(top = 6.dp))
        WiField(usuario, { usuario = cleanUser(it) }, "Usuario", leadingIcon = Icons.Rounded.Person, modifier = Modifier.padding(top = 14.dp))
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 10.dp)) {
            Checkbox(checked = accepted, onCheckedChange = { accepted = it })
            Text("Acepto los ", style = WiText.small)
            Text(
                "términos y condiciones",
                style = WiText.small.copy(color = WiCss.primary, fontWeight = FontWeight.Bold),
                modifier = Modifier.clickable { uriHandler.openUri("https://cumplewii.web.app/terminos") },
            )
        }
        WiGoldButton(
            if (loading) "Finalizando" else "Completar registro",
            { if (accepted) onComplete(usuario, "usuario") },
            Modifier.fillMaxWidth().padding(top = 12.dp),
            Icons.AutoMirrored.Rounded.Login,
            loading,
        )
    }
}

@Composable
private fun RecoverCard(loading: Boolean, onRecover: (String) -> Unit, onBack: () -> Unit) {
    var email by remember { mutableStateOf("") }
    GlassCard(Modifier.fillMaxWidth()) {
        Text("Recuperar acceso", style = WiText.h2)
        Text("Te enviaremos un enlace para restablecer tu contraseña.", style = WiText.body, modifier = Modifier.padding(top = 8.dp))
        WiField(email, { email = cleanEmail(it) }, "Email", leadingIcon = Icons.Rounded.Mail, modifier = Modifier.padding(top = 12.dp))
        WiGoldButton("Enviar enlace", { onRecover(email) }, Modifier.fillMaxWidth().padding(top = 16.dp), Icons.Rounded.Mail, loading)
        TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Volver", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center) }
    }
}
