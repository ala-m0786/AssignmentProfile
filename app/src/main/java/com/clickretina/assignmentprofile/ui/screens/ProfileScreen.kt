package com.clickretina.assignmentprofile.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.clickretina.assignmentprofile.R
import com.clickretina.assignmentprofile.data.model.UserProfile
import com.clickretina.assignmentprofile.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(paddingValues: PaddingValues,profileViewModel: ProfileViewModel = viewModel()) {

    when {
        profileViewModel.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        profileViewModel.errorMessage != null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = profileViewModel.errorMessage!!)
            }
        }

        profileViewModel.profile != null -> {
            ProfileContent(profileViewModel.profile!!)
        }
    }
}


@Composable
fun ProfileContent(userProfile: UserProfile) {

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        // Header section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF2E2E2E),
                            Color(0xFF4A148C)
                        )
                    )
                )
        ) {

            Text(
                text = userProfile.user.username,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(top = 26.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // Profile image
        Box(
            modifier = Modifier
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            @OptIn(ExperimentalGlideComposeApi::class)
            GlideImage(
                model = userProfile.user.avatar,
                contentDescription = "Profile Image",
                modifier = Modifier
                    .size(100.dp)
                    .offset(y = (-50).dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.White, CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Name
        Text(
            text = userProfile.user.name,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        // Location
        Text(
            text = "${userProfile.user.location.city}, ${userProfile.user.location.country}",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        FollowersRow(userProfile)

        Spacer(modifier = Modifier.height(16.dp))

        SocialIconsRow(userProfile, context)

        Spacer(modifier = Modifier.height(24.dp))

        ShotsSection(userProfile)
    }
}

@Composable
fun FollowersRow(userProfile: UserProfile) {
    Row(
        modifier = Modifier
            .padding(horizontal = 32.dp)
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5), RoundedCornerShape(12.dp))
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        Text(
            text = "${userProfile.user.statistics.followers} Followers",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "${userProfile.user.statistics.following} Following",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun SocialIconsRow(userProfile: UserProfile, context: Context) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        if (userProfile.user.social.website.isNotEmpty()) {
            IconButton(
                onClick = {

                    openLink(context, userProfile.user.social.website)
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.webicon),
                    contentDescription = "Website",
                    tint = Color(0xFF010121)
                )
            }
        }


        IconButton(
            onClick = {
                userProfile.user.social.profiles.forEach { item ->
                    if(item.platform == "Instagram"){
                        openLink(context, item.url)

                    }
                }
            }
        ) {
            Icon(
                painter = painterResource(R.drawable.instagram1icon),
                contentDescription = "Instagram",
                tint = Color(0xFFE82469)
            )
        }



        IconButton(
            onClick = {
                userProfile.user.social.profiles.forEach { item ->
                    if(item.platform == "Facebook"){
                        openLink(context, item.url)

                    }
                }
            }
        ) {
            Icon(
                painter = painterResource(R.drawable.facebook1icon),
                contentDescription = "Facebook",
                tint=Color(0xFF156BEF)
            )
        }

    }
}

fun openLink(context: Context, url: String) {
    if (url.isBlank()) return

    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
}


@Composable
fun ShotsSection(userProfile: UserProfile) {


    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {

        Box(
            modifier = Modifier
                .background(Color(0xFFEDE7F6), RoundedCornerShape(20.dp))
                .padding(horizontal = 24.dp, vertical = 8.dp)
        ) {
            Text(
                text = "${userProfile.user.statistics.activity.shots} Shots",
                color = Color(0xFF5E35B1)
                , style = MaterialTheme.typography.bodyLarge
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Box(
            modifier = Modifier
                .background(Color(0xFFEDE7F6), RoundedCornerShape(20.dp))
                .padding(horizontal = 24.dp, vertical = 8.dp)
        ) {
            Text(
                text = "${userProfile.user.statistics.activity.collections} Collections",
                color = Color.Gray
                , style = MaterialTheme.typography.bodyLarge
            )
        }


    }
}