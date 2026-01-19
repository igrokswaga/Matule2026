package com.example.storybook

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.storybook.databinding.ActivityStorybookBinding
import com.example.uikit.select.MatuleSelectBottomSheet
import com.example.uikit.select.SelectOption

class StorybookActivity : AppCompatActivity() {

    private lateinit var b: ActivityStorybookBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityStorybookBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.header.setTitle("Корзина")
        b.header.setLeftIcon(com.example.uikit.R.drawable.icon_chevron_left)
        b.header.setRightIcon(com.example.uikit.R.drawable.icon_delete)


        b.searchEmpty.setHint("Искать описание")
        b.searchWithClear.setHint("Искать описание")
        b.searchWithClear.text = "к"

        val genderOptions = listOf(
            SelectOption("male", "Мужской"),
            SelectOption("female", "Женский")
        )

        b.selectGenderEmpty.setOnClickListener {
            MatuleSelectBottomSheet("Пол", genderOptions) { selected ->
                b.selectGenderEmpty.value = selected.title
            }.show(supportFragmentManager, "gender")
        }
    }
}
