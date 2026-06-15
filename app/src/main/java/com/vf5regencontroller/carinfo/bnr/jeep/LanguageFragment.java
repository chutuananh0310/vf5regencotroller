package com.vf5regencontroller.carinfo.bnr.jeep;

import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.vf5regencontroller.adapter.AdapterCarInfo;
import com.vf5regencontroller.canbus.BaseFragment;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.entity.CarInfo;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LanguageFragment extends BaseFragment {
    AdapterCarInfo adapter;
    ListView mListView;
    TextView mText;
    List<CarInfo> mList = new ArrayList();
    int[] mTypeList = {1};
    IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.bnr.jeep.LanguageFragment.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            LanguageFragment.this.adapter.setValue(updateCode, DataCanbus.DATA[updateCode]);
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseFragment
    public void initView() {
        initValue();
        this.mText = (TextView) findView(R.id.tv_car_title);
        this.mListView = (ListView) findView(R.id.list_carinfo);
        initValue();
        this.adapter = new AdapterCarInfo(mActivity, this.mList);
        this.mListView.setAdapter((ListAdapter) this.adapter);
        this.mText.setVisibility(0);
        this.mText.setText(R.string.rzc_others_language_setting);
    }

    @Override // com.vf5regencontroller.canbus.BaseFragment
    public void initListener() {
    }

    @Override // com.vf5regencontroller.canbus.BaseFragment
    public int getViewLayout() {
        return R.layout.layout_list;
    }

    private void initValue() {
        this.mList.clear();
        CarInfo carInfo = new CarInfo(1, 114, R.string.rzc_others_language_setting);
        carInfo.setCmd(1, 0);
        carInfo.setDiplsys(new String[]{"English", "简体中文"});
        carInfo.setCanCycleChange(true);
        this.mList.add(carInfo);
    }

    @Override // com.vf5regencontroller.canbus.BaseFragment
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[114].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseFragment
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[114].removeNotify(this.mNotifyCanbus);
    }
}
