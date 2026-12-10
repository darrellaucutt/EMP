package net.aucutt.emp.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel

class QViewModel(
    application: Application
) : AndroidViewModel(application)  {
    private val questions = mutableListOf<Question>()

    init {
        populateData()
    }

     fun getQA() = questions.random()

    private fun populateData() {
        questions.add(
            Question(
                question = "How do you handle a situation where you expect your team to miss a deadline?",
                hint = "Keep the stakeholders well informed"
            )
        )
        questions.add(
            Question(
                question = "Can you tell me about a time when there was conflict between two team members and how you handled it?",
                hint = "a"
            )
        )
        questions.add(
            Question(
                question = "Tell me about a time when you had to shrink your team/org size?",
                hint = "a"
            )
        )
        questions.add(
            Question(
                question = "c",
                hint = "a"
            )
        )
    }
}