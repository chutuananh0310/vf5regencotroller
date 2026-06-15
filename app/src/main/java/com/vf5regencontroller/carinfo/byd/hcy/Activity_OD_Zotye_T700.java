package com.vf5regencontroller.carinfo.byd.hcy;

import android.app.Fragment;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.vf5regencontroller.adapter.AdapterCarInfo;
import com.vf5regencontroller.canbus.BaseActivityForFragment;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.canbus.TheApp;
import com.vf5regencontroller.carinfo.byd.hcy.fragment.Fragment_OD_Zotye_T700_CarSet;
import com.vf5regencontroller.carinfo.byd.hcy.fragment.Fragment_OD_Zotye_T700_CarTire;
import com.vf5regencontroller.carinfo.byd.hcy.fragment.Fragment_OD_Zotye_T700_Pm25;
import com.vf5regencontroller.entity.CarInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Activity_OD_Zotye_T700 extends BaseActivityForFragment {
    AdapterCarInfo adapter;
    ListView mListView;
    TextView mText;
    List<CarInfo> mList = new ArrayList();
    List<Fragment> mFrags = new ArrayList();
    String[] titles = {"PM2.5", TheApp.getInstance().getString(R.string.wc_jianianhua_main_settings_title), TheApp.getInstance().getString(R.string.tire_pressure)};

    @Override // com.vf5regencontroller.canbus.BaseActivityForFragment, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_list);
        this.mText = (TextView) findViewById(R.id.tv_car_title);
        this.mListView = (ListView) findViewById(R.id.list_carinfo);
        initValue();
        this.adapter = new AdapterCarInfo(this, this.mList);
        this.mListView.setAdapter((ListAdapter) this.adapter);
        this.mText.setVisibility(0);
        this.mText.setText(R.string.wc_jianianhua_settings_title);
    }

    private void initValue() {
        Fragment frag = new Fragment_OD_Zotye_T700_Pm25();
        this.mFrags.add(frag);
        Fragment frag2 = new Fragment_OD_Zotye_T700_CarSet();
        this.mFrags.add(frag2);
        Fragment frag3 = new Fragment_OD_Zotye_T700_CarTire();
        this.mFrags.add(frag3);
        for (int i = 0; i < this.titles.length; i++) {
            CarInfo carInfo = new CarInfo(11, 0, this.titles[i]);
            carInfo.setFragment(this.mFrags.get(i));
            this.mList.add(carInfo);
        }
    }
}
