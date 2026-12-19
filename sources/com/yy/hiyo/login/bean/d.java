package com.yy.hiyo.login.bean;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;

/* JADX INFO: loaded from: classes8.dex */
public class d extends a {

    @StringRes
    public int c;

    @DrawableRes
    public int d;

    @ColorRes
    public int e;

    public d(LoginTypeData r1) {
        super(r1);
        this.e = R.color.white;
    }
}
