package com.example.composelearningpractice.layouts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.min

@Preview
@Composable
private fun BoundByMin() {
    Surface(
        modifier = Modifier
            .size(100.dp)
            //surface color parameter sits on top background color
            .background(Color.Yellow)
            .border(BorderStroke(width = 2.5.dp, color = Color.Red))
            .padding(10.dp)
            // min incoming bounds is 100 - (10 + 10) = 80 for Height
            // min incoming bounds is 100 - (10 + 10) = 80 for Width
            // size = 50 has no effect
            .size(50.dp)
            .border(width = 2.5.dp, color = Color.Magenta)
            .background(Color.Black)
            .padding(5.dp)
            // min incoming bounds is 80 - (5 + 5) = 70 for Height
            // min incoming bounds is 80 - (5 + 5) = 70 for Width
            // size = 50 still has no effect
            .size(50.dp)
        ,
        color = Color.Green
    ) {
        Surface(
            modifier = Modifier
                //doesn't override incoming bounds or do anything to
                // incoming set size of 70 x 70
                .size(60.dp)
                // Still trying to understand how these two affect the blue background visibility
//                .wrapContentSize()
//                .sizeIn(60.dp, minHeight = 60.dp)
                .background(color = Color.Blue)
//                .padding(5.dp)
                /** The "Reporting Up" Logic: 1.requiredSize(50.dp) (the bottom-most modifier):
                 * It ignores the parent's constraints and measures the actual Surface content
                 * (and its internal White background) at exactly 50dp x 50dp.
                 * It then "reports" 50dp back up the chain. 2.The second .size(60.dp)
                 * (just above requiredSize): It receives that 50dp report. It wants to be 60dp,
                 * but because the parent (the outer Surface) is still forcing a minimum of 70dp,
                 * this modifier is coerced to 70dp. It reports 70dp back up. 3..background(Color.Blue):
                 * This is a drawing modifier. It draws on the size reported by the modifier
                 * immediately below it. Because the modifier below it (the coerced size(60))
                 * reported 70dp, the Blue background paints a 70dp x 70dp square.
                 *
                 * Why it failed in the "previous" version: If you had removed that
                 * second .size(60.dp) 1.requiredSize(50.dp) would report 50dp directly to the
                 * background modifier. 2.The background would then draw Blue on a 50dp x 50dp
                 * area. 3.The Surface would then draw White on that same 50dp x 50dp area.
                 * 4.Result: Blue is perfectly covered by White (obscured).
                 * **/
//                .size(60.dp)
//                .border(5.dp, color = Color.Magenta)
                // overrides incoming bounds of parent surface
                .requiredSize(50.dp)
            ,
            color = Color.White
        ) { }
    }
}

@Preview(showBackground = true)
@Composable
private fun MaxObtainable() {
    /**
     * Box, Column & Row don't automatically override
     * size constraints of children elements for their own
     */
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(200.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(175.dp)
                .background(Color.Cyan)
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxHeight()
                    .width(140.dp)
                    .background(Color.Yellow)
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .size(110.dp)
                        .background(Color.Red)
                ) { }
            }
        }
    }
}

@Preview
@Composable
private fun SurfaceMinByMax() {
    /**
     * Surface nested within Surface automatically respects the
     * size constraints of its parents unless overridden by child.
     */
    Surface(
        modifier = Modifier
            .size(100.dp)
        ,
        color = Color.Magenta
    ) {
        Surface(
            modifier = Modifier
                .size(50.dp)
            ,
            color = Color.Yellow
        ) {

        }
    }
}

@Preview
@Composable
private fun Boxes() {
    Box(
        modifier = Modifier.size(700.dp)
    ) {
        Box(Modifier
            .fillMaxSize()
            .background(Color.Cyan))
        Box(
            Modifier
                .matchParentSize()
                .padding(top = 20.dp, bottom = 20.dp)
                .background(Color.Yellow)
        )
        Box(Modifier
            .matchParentSize()
            .padding(40.dp)
            .background(Color.Magenta))
        Box(Modifier
            .align(Alignment.Center)
            .size(300.dp, 300.dp)
            .background(Color.Green))
        Box(Modifier
            .align(Alignment.TopStart)
            .size(150.dp, 150.dp)
            .background(Color.Red))
        Box(Modifier
            .align(Alignment.BottomEnd)
            .size(150.dp, 150.dp)
            .background(Color.Blue))
    }
}

@Preview
@Composable
private fun AspectRatios() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
//            .width(100.dp)
            .height(100.dp)
            /** AspectRatio overrides incoming constraints automatically**/
            .aspectRatio(1.5f, true)
            .background(color = Color.Gray)
    ) { }
}