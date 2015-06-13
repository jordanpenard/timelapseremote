package fr.penard.timelapseremote;

import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;


/**
 * Created by jordan on 13/06/15.
 */
public class DrawerAdapter extends RecyclerView.Adapter<DrawerAdapter.ViewHolder> {


    private FragmentCollection fragmentCollection;

    DrawerAdapterCallback mainActivityCallback;


    // Creating a ViewHolder which extends the RecyclerView View Holder
    // ViewHolder are used to to store the inflated views in order to recycle them

    public static class ViewHolder extends RecyclerView.ViewHolder implements RecyclerView.OnClickListener {

        TextView textView;
        ImageView imageView;

        DrawerAdapterCallback callback;


        public ViewHolder(View itemView, DrawerAdapterCallback callback) {                 // Creating ViewHolder Constructor with View and viewType As a parameter
            super(itemView);
            itemView.setClickable(true);
            itemView.setOnClickListener(this);

            this.callback = callback;

            textView = (TextView) itemView.findViewById(R.id.rowText); // Creating TextView object with the id of textView from item_row.xml
            imageView = (ImageView) itemView.findViewById(R.id.rowIcon);// Creating ImageView object with the id of ImageView from item_row.xml
        }

        @Override
        public void onClick(View v) {
            callback.onItemClicked(getPosition());
        }
    }



    DrawerAdapter(FragmentCollection fragmentCollection, MainActivity mainActivity) {
        this.fragmentCollection = fragmentCollection;

        try{
            mainActivityCallback = (DrawerAdapterCallback)mainActivity;
        }
        catch(Exception e) {
            throw new RuntimeException("MainActivity have to implement DrawerAdapterCallback");
        }
    }



    //Below first we ovverride the method onCreateViewHolder which is called when the ViewHolder is
    //Created, In this method we inflate the item_row.xml layout if the viewType is Type_ITEM or else we inflate header.xml
    // if the viewType is TYPE_HEADER
    // and pass it to the view holder

    @Override
    public DrawerAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.navigation_item_row,parent,false); //Inflating the layout

        ViewHolder vhItem = new ViewHolder(v, mainActivityCallback); //Creating ViewHolder and passing the object of type view

        return vhItem; // Returning the created object

        //inflate your layout and pass it to view holder

    }


    //Next we override a method which is called when the item in a row is needed to be displayed, here the int position
    // Tells us item at which position is being constructed to be displayed and the holder id of the holder object tell us
    // which view type is being created 1 for item row
    @Override
    public void onBindViewHolder(DrawerAdapter.ViewHolder holder, int position) {
        // position by 1 and pass it to the holder while setting the text and image
        holder.textView.setText(fragmentCollection.getFragmentName(position)); // Setting the Text with the array of our Titles
        holder.imageView.setImageResource(fragmentCollection.getFragmentIcon(position));// Setting the image with array of our icons
    }

    // This method returns the number of items present in the list
    @Override
    public int getItemCount() {
        return fragmentCollection.getFragmentCount();
    }


    public interface DrawerAdapterCallback{
        void onItemClicked (int itemClicked);
    }
}
