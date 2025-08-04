package nz.ac.canterbury.seng303.lab1

import android.icu.util.Calendar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import kotlinx.serialization.Serializable
import java.text.SimpleDateFormat
import java.util.Locale

@Serializable
class Note (
    val id: Int,
    val title: String,
    val content: String,
    val timestamp: Long,
    val isArchived: Boolean,
    val imageUrl: String
){
    /**
     * Simple function to convert a timestamp to a human readable form
     */
    fun readableTime(): String {
        val dateFormat = SimpleDateFormat("MMM dd, yyyy hh:mm a", Locale.getDefault())
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = this.timestamp
        return dateFormat.format(calendar.time)
    }
    companion object {
        /**
         * Gets a list of basic (pre-defined) notes
         */
        fun getNotes(): List<Note> {
            return listOf(
                Note(
                    1,
                    "Meeting Agenda",
                    "Discuss project updates and future plans.",
                    1637653200000,
                    false,
                    "https://picsum.photos/seed/1/200"
                ),
                Note(2, "Shopping List", "Milk, eggs, bread, and coffee.", 1637725200000, false,"https://picsum.photos/seed/1/200"),
                Note(3, "Project Deadline", "Submit the final report by Friday.", 1637811600000, true,"https://picsum.photos/seed/1/200"),
                Note(
                    4,
                    "Birthday Gift Ideas",
                    "Consider getting a book or a gadget.",
                    1637898000000,
                    false,
                    "https://picsum.photos/seed/1/200"
                ),
                Note(
                    5,
                    "Book Recommendations",
                    "Check out 'The Great Gatsby' and 'To Kill a Mockingbird'.",
                    1637984400000,
                    false,
                    "https://picsum.photos/seed/1/200"
                ),
                Note(6, "Go out to dinner with the boys", "It's dinner time.", 1638004400000, true,"https://picsum.photos/seed/1/200"),
                Note(
                    7,
                    "Vacation Plans",
                    "Book flights, reserve hotels, and create itinerary.",
                    1638070800000,
                    false,
                    "https://picsum.photos/seed/1/200"
                ),
                Note(
                    8,
                    "Fitness Goals",
                    "Set workout schedule and plan healthy meals.",
                    1638157200000,
                    true,
                    "https://picsum.photos/seed/1/200"
                ),
                Note(
                    9,
                    "Project Kickoff",
                    "Prepare presentation and gather project team.",
                    1638243600000,
                    true,
                    "https://picsum.photos/seed/1/200"
                ),
                Note(
                    10,
                    "Gardening Checklist",
                    "Buy seeds, plant flowers, and water garden regularly.",
                    1638330000000,
                    false,
                    "https://picsum.photos/seed/1/200"
                )
            )
        }
    }

}
