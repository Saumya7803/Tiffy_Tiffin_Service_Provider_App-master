package logic.mania.tiffy.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import logic.mania.tiffy.activity.TiffinDetailsActivity
import logic.mania.tiffy.R
import org.json.JSONArray

class DummyAdapter(val jsonArray: JSONArray, val context: Context?) :
    RecyclerView.Adapter<DummyAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(
                context
            ).inflate(R.layout.items, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.v_name.text = jsonArray.getJSONObject(position).getString("name")
        holder.v_price.text = jsonArray.getJSONObject(position).getString("price")
        holder.v_rating.text = jsonArray.getJSONObject(position).getString("rating")
        holder.v_time.text = jsonArray.getJSONObject(position).getString("time")

        Glide.with(context!!)
            .load(jsonArray.getJSONObject(position).getString("tif_img"))
          //  .circleCrop()
            .error(R.drawable.logo)
            .diskCacheStrategy(DiskCacheStrategy.NONE)
            .placeholder(R.drawable.logo)
            .into(holder.v_tif_img)




        holder.v_card_view.setOnClickListener {

            val i = Intent(context, TiffinDetailsActivity::class.java)
            i.putExtra("tif_img",jsonArray.getJSONObject(position).getString("tif_img"))
            context!!.startActivity(i)
        }


    }
    override fun getItemCount() = jsonArray.length()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val v_name: TextView = view.findViewById(R.id.name)
        val v_price: TextView = view.findViewById(R.id.price)
        val v_rating: TextView = view.findViewById(R.id.rating)
        val v_time: TextView = view.findViewById(R.id.time)
        val v_card_view: CardView = view.findViewById(R.id.card_view)
        val v_tif_img: ImageView = view.findViewById(R.id.tif_img)

    }
}
