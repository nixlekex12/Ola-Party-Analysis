package com.yy.pushsvc.facknotification;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.template.NoficationBar;
import com.yy.pushsvc.template.OnViewClickListener;
import com.yy.pushsvc.template.PushNotModleUtil;
import com.yy.pushsvc.template.TemplateManager;
import com.yy.pushsvc.template.ViewEntity;
import com.yy.pushsvc.template.YYPushCustomViewUtil;
import com.yy.pushsvc.util.PushLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ViewBuilder {

    class MyViewClickListener implements OnViewClickListener {
        private NotificationActivity act;
        final /* synthetic */ ViewBuilder this$0;

        public MyViewClickListener(ViewBuilder r1, NotificationActivity r2) {
            this.this$0 = r1;
            this.act = r2;
        }

        @Override // com.yy.pushsvc.template.OnViewClickListener
        public void onViewClick(Intent r3) {
            this.act.sendBroadcast(r3);
            ViewBuilder.access$000(this.this$0, this.act, r3);
            this.act.finishAct();
        }
    }

    public ViewBuilder() {
    }

    static /* synthetic */ void access$000(ViewBuilder r0, Context r1, Intent r2) {
        r0.reportClick(r1, r2);
    }

    private void defaultClick(View r2, final NotificationEntity r3, final NotificationActivity r4) {
        if (r2 == null) goto L8;
        if (r4 == null) goto L9;
        if (r3 == null) goto L10;
        r2.setOnClickListener(new AnonymousClass1(this, r3, r4));
        return;
    L10:
        return;
    L9:
        return;
    }

    private void reportClick(Context r6, Intent r7) {
        if (r7 == null) goto L10;
        long r0 = r7.getLongExtra(RemoteMessageConst.MSGID, 0);     // Catch: Throwable -> L5
        String r2 = r7.getStringExtra("pushId");     // Catch: Throwable -> L5
        String r8 = r7.getStringExtra("channelType");     // Catch: Throwable -> L5
        Property r3 = new Property();     // Catch: Throwable -> L5
        r3.putString("msgid", String.valueOf(r0));     // Catch: Throwable -> L5
        r3.putString("pushid", String.valueOf(r2));     // Catch: Throwable -> L5
        PushReporter.getInstance().reportNotificationEventToHiido(r6, "PushFackNotificationClicked", r8, r3);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        PushLog.inst().log("FackViewBuilder,reportClick,erro=" + th);
        return;
    }

    public View getNotificationView(NotificationEntity r17, LinearLayout r18, NotificationActivity r19) {
        YYPushCustomViewUtil r14 = new YYPushCustomViewUtil();
        JSONObject r8 = new JSONObject(r17.payload);     // Catch: Throwable -> L23
        String r11 = PushNotModleUtil.getInstance(r19).getFromData(r17.pushModel + "");     // Catch: Throwable -> L23
        if (TextUtils.isEmpty(r11) == false) goto L14;
        String r3 = r17.title;     // Catch: Throwable -> L23
        String r4 = r17.desc;     // Catch: Throwable -> L23
        View r15 = LayoutInflater.from(r19).inflate(R.layout.view_notification_default, r18, false);     // Catch: Throwable -> L23
        ((ImageView) r15.findViewById(R.id.iv_head)).setImageResource(TemplateManager.getInstance().getConfig().getLargeIconResourceId());     // Catch: Throwable -> L12
        TextView r2 = (TextView) r15.findViewById(R.id.tv_title);     // Catch: Throwable -> L12
        r2.setText(r3);     // Catch: Throwable -> L12
        TextView r5 = (TextView) r15.findViewById(R.id.tv_content);     // Catch: Throwable -> L12
        r5.setText(r4);     // Catch: Throwable -> L12
        if (new NoficationBar().isDarkNotificationBar(r19) == false) goto L10;
        r2.setTextColor(-1);     // Catch: Throwable -> L12
        r5.setTextColor(-1);     // Catch: Throwable -> L12
    L10:
        defaultClick(r15, r17, r19);     // Catch: Throwable -> L12
    L26:
        return r15;
    L14:
        r14.init(r17.pushId, r17.msgId, r17.channelType, r8, r19, false, r11, TemplateManager.getInstance().getConfig().getImgFailCallback());     // Catch: Throwable -> L23
        ViewEntity r0 = r14.parsePushCustomContent(false, r18, new MyViewClickListener(this, r19));     // Catch: Throwable -> L23
        if (r0 == null) goto L19;
        View r1 = r0.mView;     // Catch: Throwable -> L23
        if (r1 == null) goto L19;
        r15 = r1;
    L20:
        if (r15 == null) goto L26;
        r14.handlePushImages();     // Catch: Throwable -> L12
    L19:
        r15 = null;
    L12:
        th = th;
    L25:
        PushLog.inst().log("FackViewBuilder,showNotification(),erro=" + th.toString());
    L23:
        th = th;
        r15 = null;
        goto L25
    }
}
