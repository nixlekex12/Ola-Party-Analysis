package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class BigFaceMsg extends BaseImMsg {

    @Nullable
    private FaceDbBean faceDbBean;

    @Nullable
    private String faceId;

    @NotNull
    private ArrayList<FaceDbBean.b> result;

    @KvoFieldAnnotation(name = "resultBack")
    @NotNull
    private String resultBack;
    public boolean showAnimate;

    public BigFaceMsg() {
        this.result = new ArrayList();
        this.resultBack = "";
        this.showAnimate = false;
    }

    public BigFaceMsg(@NotNull BaseImMsg r1) {
        super(r1);
        this.result = new ArrayList();
        this.resultBack = "";
        this.showAnimate = false;
    }

    public static void addResult(BigFaceMsg r1, List<FaceDbBean.b> r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r.f(r2) == true) goto L8;
        r1.getResult().addAll(r2);
        r1.setResultBack("finish");
        return;
    }

    @Nullable
    public final FaceDbBean getFaceDbBean() {
        return this.faceDbBean;
    }

    @Nullable
    public final String getFaceId() {
        return this.faceId;
    }

    @NotNull
    public final ArrayList<FaceDbBean.b> getResult() {
        return this.result;
    }

    @NotNull
    public final String getResultBack() {
        return this.resultBack;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        if (isRevokeMsg() == false) goto L7;
        return super.getSessionTips();
    L7:
        return p1.o("%s: %s", new Object[]{getNick(), x0.k(R.string.title_big_emoji_tag)});
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public boolean isDisposable(boolean r5) {
        if (com.yy.appbase.account.b.n() == getFrom()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public void onUpdate(@Nullable BaseImMsg r7) {
        super.onUpdate(r7);
        if (r7 == null) goto L22;
        List<MsgSection> r8 = r7.getSections();
        if (r8 == null) goto L34;
        Iterator<T> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L35;
        MsgSection r0 = (MsgSection) r9.next();
        if (p1.G(r0.getExtention()) == false) goto L8;
        JSONArray r1 = com.yy.base.utils.json.a.f(r0.getExtention()).optJSONArray("result");     // Catch: JSONException -> L20
        int r2 = 0;
        if (r1 == null) goto L17;
        int r3 = r1.length();     // Catch: JSONException -> L20
        int r4 = 0;
    L14:
        if (r2 >= r3) goto L16;
        JSONObject r5 = com.yy.base.utils.json.a.f(r1.getString(r2));     // Catch: JSONException -> L20
        FaceDbBean.b r6 = new FaceDbBean.b();     // Catch: JSONException -> L20
        r6.a = r5.optString("key");     // Catch: JSONException -> L20
        r6.b = r5.optInt("rand_val");     // Catch: JSONException -> L20
        this.result.add(r6);     // Catch: JSONException -> L20
        r2 = r2 + 1;     // Catch: JSONException -> L20
        r4 = 1;
        goto L14
    L16:
        r2 = r4;
    L17:
        if (r2 == 0) goto L8;
        setResultBack("finish");     // Catch: JSONException -> L20
    L20:
        e = move-exception;
        e.printStackTrace();
        goto L8
    L35:
        return;
    L34:
        return;
    }

    public final void setFaceDbBean(@Nullable FaceDbBean r1) {
        this.faceDbBean = r1;
    }

    public final void setFaceId(@Nullable String r1) {
        this.faceId = r1;
    }

    public void setResult(@NotNull ArrayList r1) {
        this.result = r1;
    }

    public void setResultBack(@NotNull String r2) {
        setValue("resultBack", r2);
    }
}
