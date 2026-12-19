package com.yy.hiyo.login.language;

import android.app.Dialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.hiyo.login.v0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class f extends l {

    class a implements com.yy.framework.core.ui.dialog.frame.f {
        private SelectLanguageView.LanguageType a;
        final /* synthetic */ f b;

        /* JADX INFO: renamed from: com.yy.hiyo.login.language.f$a$a, reason: collision with other inner class name */
        class RunnableC2056a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2056a(a r1) {
                this.a = r1;
            }

            public static /* synthetic */ void a(RunnableC2056a r0) {
                r0.b();
            }

            private /* synthetic */ void b() {
                Message r0 = Message.obtain();
                r0.what = com.yy.framework.core.d.APP_EXIT;
                r0.obj = Boolean.TRUE;
                this.a.b.sendMessageSync(r0);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.b(this.a) != null) goto L5;
                return;
            L5:
                if (com.yy.hiyo.login.base.language.a.d(a.b(this.a).getLanguage()) == true) goto L7;
                return;
            L7:
                if (a.b(this.a) != SelectLanguageView.LanguageType.EN) goto L9;
                String r0 = "1";
            L10:
                v0.d(r0);
                u.X(new e(this), 500);
                return;
            L9:
                r0 = "2";
                goto L10
            }
        }

        a(f r1) {
            this.b = r1;
        }

        public static /* synthetic */ void a(a r0, SelectLanguageView.LanguageType r1) {
            r0.c(r1);
        }

        static /* synthetic */ SelectLanguageView.LanguageType b(a r0) {
            return r0.a;
        }

        private /* synthetic */ void c(SelectLanguageView.LanguageType r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return 0;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(final Dialog r4) {
            SelectLanguageView r0 = new SelectLanguageView(f.uO(this.b));
            r0.setLanguageSelectListener(new c(this));
            FragmentActivity r1 = this.b.getActivity();
            Objects.requireNonNull(r4);
            r4.setContentView(j.Y(r1, new d(r4)).s(R.string.short_tips_setting_language_title).k(r0).o(true).n(true).p(R.string.short_tips_ok_reboot).m(true).r(new RunnableC2056a(this)).j());
        }
    }

    class b implements com.yy.framework.core.ui.dialog.frame.f {
        final /* synthetic */ RadioGroup a;
        final /* synthetic */ f b;

        b(f r1, RadioGroup r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return 0;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(Dialog r4) {
            this.a.setBackgroundResource(R.drawable.dialog_background);
            r4.setContentView(this.a, new ViewGroup.LayoutParams(-2, -2));
        }
    }

    public f(m r1) {
        super(r1);
    }

    public static /* synthetic */ void tO(f r0, com.yy.base.callback.a r1, RadioGroup r2, int r3) {
        r0.wO(r1, r2, r3);
    }

    static /* synthetic */ Context uO(f r0) {
        return r0.mContext;
    }

    @RequiresApi
    private void vO(final com.yy.base.callback.a<String> r9) {
        RadioGroup r0 = new RadioGroup(com.yy.base.g.b);
        HashMap r1 = new HashMap();
        r1.put("en", "英语");
        r1.put("ar", "阿拉伯");
        r1.put("es", "西班牙");
        r1.put("hi", "印地语");
        r1.put("in", "印尼");
        r1.put("ja", "日本");
        r1.put("ko", "韩国");
        r1.put("ms", "马来");
        r1.put("pt", "葡萄牙");
        r1.put("ru", "俄语");
        r1.put("th", "泰语");
        r1.put("vi", "越南");
        r1.put("zh", "中文");
        r1.put("ur", "乌尔都语");
        r1.put("tr", "土耳其语");
        Set r2 = r1.keySet();
        String r3 = Locale.getDefault().getLanguage();
        Iterator r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        String r5 = (String) r4.next();
        RadioButton r6 = new RadioButton(com.yy.base.g.b);
        r6.setText(r5 + "_" + ((String) r1.get(r5)));
        r6.setTextColor(-16777216);
        r6.setTag(r5);
        r6.setId(View.generateViewId());
        if (r3.equalsIgnoreCase(new Locale(r5).getLanguage()) == false) goto L8;
        r6.setChecked(true);
    L8:
        r0.addView(r6);
        goto L4
    L9:
        r0.setOnCheckedChangeListener(new com.yy.hiyo.login.language.b(this, r9));
        this.mDialogLinkManager.x(new b(this, r0));
    }

    private /* synthetic */ void wO(com.yy.base.callback.a r3, RadioGroup r4, int r5) {
        RadioButton r6 = (RadioButton) r4.findViewById(r5);
        r6.setTextSize(16.0f);
        com.yy.hiyo.login.base.language.a.d("" + r6.getTag());
        this.mDialogLinkManager.a();
        r3.onResponse(r6.getText() + "");
    }

    private void xO() {
        a r0 = new a(this);
        this.mDialogLinkManager.x(r0);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.framework.core.d.SHOW_CHANGED_LANGUAGE_DIALOG) goto L6;
        xO();
        return;
    L6:
        if (r0 != com.yy.framework.core.d.SHOW_CHANGED_LANGUAGE_DIALOG_DEBUG) goto L10;
        vO((com.yy.base.callback.a) r3.obj);
        return;
    }
}
