package com.yy.hiyo.mixmodule.cdntest;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes8.dex */
public class c extends YYFrameLayout {
    private Context a;
    private YYLinearLayout b;
    private YYLinearLayout c;
    private YYLinearLayout d;
    private RadioGroup f;
    private String g;

    public c(@NonNull Context r1) {
        super(r1);
        this.a = r1;
        initView();
    }

    public static /* synthetic */ void gc(c r0, RadioGroup r1, int r2) {
        r0.hc(r1, r2);
    }

    private /* synthetic */ void hc(RadioGroup r1, int r2) {
        if (r2 != R.id.rb_url_baidu) goto L7;
        String r3 = "https://www.baidu.com/a/b.zip";
    L5:
        this.g = r3;
        return;
    L7:
        if (r2 != R.id.rb_uri_google) goto L10;
        r3 = "https://www.google.com/a/b.zip";
        goto L5
    L10:
        if (r2 != R.id.rb_uri_sina) goto L13;
        r3 = "https://www.sina.com/a/b.zip";
        goto L5
    }

    private void initView() {
        LayoutInflater.from(this.a).inflate(R.layout.layout_cdn_test_page, this);
        this.b = (YYLinearLayout) findViewById(R.id.ll_get_host);
        this.c = (YYLinearLayout) findViewById(R.id.ll_host_error);
        this.d = (YYLinearLayout) findViewById(R.id.ll_host_success);
        RadioGroup r0 = (RadioGroup) findViewById(R.id.rg_uri_setting);
        this.f = r0;
        r0.setOnCheckedChangeListener(new b(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
