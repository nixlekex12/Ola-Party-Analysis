package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class TTDislikeListView extends ListView {
    private String Jd;
    private String NB;
    private AdapterView.OnItemClickListener icD;
    protected IListenerManager pvs;
    private final AdapterView.OnItemClickListener sUS;
    private String vG;

    public TTDislikeListView(Context r1) {
        super(r1);
        this.sUS = new AnonymousClass1(this);
        pvs();
    }

    static /* synthetic */ AdapterView.OnItemClickListener Jd(TTDislikeListView r0) {
        return r0.icD;
    }

    static /* synthetic */ String icD(TTDislikeListView r0) {
        return r0.Jd;
    }

    static /* synthetic */ String pvs(TTDislikeListView r0) {
        return r0.vG;
    }

    private void pvs() {
        super.setOnItemClickListener(this.sUS);
    }

    public static void pvs(final int r2, final String r3) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L5;
        return;
    L5:
        final String r1 = "DislikeClosed_unregisterMultiProcessListener";
        ae.vG(new AnonymousClass4(r1, r2, r3), 5);
    }

    public static void pvs(final int r2, final String r3, final com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs r4) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L5;
        return;
    L5:
        final String r1 = "DislikeClosed_registerMultiProcessListener";
        ae.vG(new AnonymousClass3(r1, r2, r4, r3), 5);
    }

    static /* synthetic */ void pvs(TTDislikeListView r0, String r1) {
        r0.pvs(r1);
    }

    private void pvs(final String r3) {
        final String r1 = "Reward_executeMultiProcessCallback";
        ae.vG(new AnonymousClass2(this, r1, r3), 5);
    }

    static /* synthetic */ String vG(TTDislikeListView r0) {
        return r0.NB;
    }

    protected IListenerManager pvs(int r2) {
        if (this.pvs != null) goto L6;
        this.pvs = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs().pvs(r2));
    L6:
        return this.pvs;
    }

    public void setClosedListenerKey(String r1) {
        this.NB = r1;
    }

    public void setDislikeSource(String r1) {
        this.Jd = r1;
    }

    public void setMaterialMeta(String r1) {
        this.vG = r1;
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(@Nullable AdapterView.OnItemClickListener r1) {
        this.icD = r1;
    }
}
