package edu.csci448.examples.samodelkin.ui.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import edu.csci448.examples.samodelkin.R

@Composable
fun AvatarImage(imageSize: Dp, assetPath: String?) {
    if(assetPath != null) {
        val assetNumber = assetPath
            .substringAfter("character")
            .let {
                it
                    .substring( it.indexOf("/") + "character".length + 1)
                    .substringBefore(".")
                    .toInt()
            }
        Box {
            if(assetNumber in 51..98 || assetNumber in 141..188) {
                AsyncImage(
                    modifier = Modifier
                        .width(imageSize)
                        .height(imageSize)
                        .padding(4.dp),
                    model = "file:///android_asset/characters/bg.png",
                    contentDescription = stringResource(id = R.string.avatar_label)
                )
            }
            AsyncImage(
                modifier = Modifier
                    .width(imageSize)
                    .height(imageSize)
                    .padding(4.dp),
                model = assetPath,
                contentDescription = stringResource(id = R.string.avatar_label)
            )
        }
    }
}