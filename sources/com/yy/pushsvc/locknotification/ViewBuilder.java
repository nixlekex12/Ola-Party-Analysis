package com.yy.pushsvc.locknotification;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.pushsvc.template.OnViewClickListener;
import com.yy.pushsvc.template.PushNotModleUtil;
import com.yy.pushsvc.template.TemplateManager;
import com.yy.pushsvc.template.ViewEntity;
import com.yy.pushsvc.template.YYPushCustomViewUtil;
import com.yy.pushsvc.util.PushLog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ViewBuilder {
    private FackClickManager fackClickManager;

    class MyViewClickListener implements OnViewClickListener {
        private Activity act;
        final /* synthetic */ ViewBuilder this$0;

        public MyViewClickListener(ViewBuilder r1, Activity r2) {
            this.this$0 = r1;
            this.act = r2;
        }

        @Override // com.yy.pushsvc.template.OnViewClickListener
        public void onViewClick(Intent r3) {
            ViewBuilder.access$000(this.this$0).onClick(this.act, r3);
        }
    }

    public ViewBuilder() {
        this.fackClickManager = new FackClickManager();
    }

    static /* synthetic */ FackClickManager access$000(ViewBuilder r0) {
        return r0.fackClickManager;
    }

    private View getPageView(final Activity r3, View r4, String r5, final LockInfo r6, String r7) {
        View r0 = View.inflate(r3, R.layout.item_viewpage, null);
        ((LinearLayout) r0.findViewById(R.id.llTemplate)).addView(r4);
        TextView r8 = (TextView) r0.findViewById(R.id.tvTitle);
        TextView r1 = (TextView) r0.findViewById(R.id.tvContent);
        r8.setText(r5);
        r1.setText(r7);
        TextView r9 = (TextView) r0.findViewById(R.id.tvGO);
        r0.setOnClickListener(new AnonymousClass1(this, r6, r3));
        return r0;
    }

    public List<View> getNotificationView(Activity r25, ArrayList<LockInfo> r26, boolean r27) {
        String r11 = "";
        ArrayList r12 = new ArrayList();
        int r13 = r26.size();     // Catch: Throwable -> L35
        if (r13 <= 0) goto L38;
        if (r26.size() >= 3) goto L8;
    L10:
        int r14 = 1;
    L11:
        int r10 = 0;
    L12:
        if (r10 >= r14) goto L38;
        int r9 = 0;
    L14:
        if (r9 >= r13) goto L33;
        YYPushCustomViewUtil r8 = new YYPushCustomViewUtil();     // Catch: Throwable -> L35
        LockInfo r6 = r26.get(r9);     // Catch: Throwable -> L35
        ClipLinearview r5 = new ClipLinearview(r25);     // Catch: Throwable -> L35
        if (r27 == false) goto L18;
        int r1 = -16777216;
    L19:
        r5.setBackgroundColor(r1);     // Catch: Throwable -> L35
        JSONObject r3 = new JSONObject(r6.payload);     // Catch: Throwable -> L35
        String r16 = r3.optString("title", "Hi ~");     // Catch: Throwable -> L35
        String r17 = r3.optString("desc", "You got one message");     // Catch: Throwable -> L35
        int r2 = r3.getInt("yycustompushlargetype");     // Catch: Throwable -> L35
        String r18 = PushNotModleUtil.getInstance(r25).getFromData(r2 + r11);     // Catch: Throwable -> L35
        if (TextUtils.isEmpty(r18) == true) goto L28;
        String r19 = r11;
        YYPushCustomViewUtil r15 = r8;
        int r20 = r9;
        int r110 = r10;
        r8.init(r6.pushId + r11, r6.msgId, r6.channelType, r3, r25, true, r18, TemplateManager.getInstance().getConfig().getImgFailCallback());     // Catch: Throwable -> L35
        ViewEntity r4 = r15.parsePushCustomContent(false, r5, new MyViewClickListener(this, r25));     // Catch: Throwable -> L31
        if (r4 == null) goto L29;
        View r7 = r4.mView;     // Catch: Throwable -> L31
        if (r7 == null) goto L29;
        r5.addView(r7);     // Catch: Throwable -> L31
        r12.add(getPageView(r25, r5, r16, r6, r17));     // Catch: Throwable -> L31
    L29:
        r15.handlePushImages();     // Catch: Throwable -> L31
        r9 = r20 + 1;
        r10 = r110;
        r11 = r19;
    L31:
        th = th;
    L37:
        PushLog.inst().log("LockViewBuilder,showNotification(),erro=" + th.toString());
        goto L38
    L28:
        r20 = r9;
        r110 = r10;
        r19 = r11;
        r15 = r8;
        goto L29
    L18:
        r1 = -1;
        goto L19
    L33:
        r10 = r10 + 1;
        goto L12
    L8:
        if (r26.size() >= 6) goto L10;
        r14 = 2;
    L38:
        return r12;
    L35:
        th = th;
        goto L37
    }
}
