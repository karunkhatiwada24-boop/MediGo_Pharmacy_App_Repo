package com.example.medigo_project.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.medigo_project.ui.theme.PrimaryTeal

@Composable
fun CategoryChip(
    categoryName: String,
    isSelected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilterChip(
        selected = isSelected,
        onClick = onSelect,
        label = { Text(text = categoryName) },
        shape = RoundedCornerShape(20.dp),
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = PrimaryTeal,
            selectedLabelColor = Color.White,
            containerColor = Color(0xFFE2E8F0),
            labelColor = Color(0xFF334155)
        ),
        modifier = modifier
    )
}
