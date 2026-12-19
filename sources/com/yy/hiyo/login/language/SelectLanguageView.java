package com.yy.hiyo.login.language;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.e0;

/* JADX INFO: loaded from: classes8.dex */
public class SelectLanguageView extends YYLinearLayout {
    private a a;

    public static final enum LanguageType extends Enum<LanguageType> {
        private static final /* synthetic */ LanguageType[] $VALUES = null;
        public static final LanguageType EN = null;
        public static final LanguageType HINDI = null;
        private String lang;

        static {
            LanguageType r0 = new LanguageType("EN", 0, "en");
            EN = r0;
            LanguageType r1 = new LanguageType("HINDI", 1, "hi");
            HINDI = r1;
            $VALUES = new LanguageType[]{r0, r1};
        }

        private LanguageType(String r1, int r2, String r3) {
            super(r1, r2);
            this.lang = r3;
        }

        public static LanguageType valueOf(String r1) {
            return (LanguageType) Enum.valueOf(LanguageType.class, r1);
        }

        public static LanguageType[] values() {
            return (LanguageType[]) $VALUES.clone();
        }

        public String getLanguage() {
            return this.lang;
        }
    }

    public interface a {
        void a(LanguageType r1);
    }

    public SelectLanguageView(Context r1) {
        super(r1);
        s(null);
    }

    public SelectLanguageView(Context r1, AttributeSet r2) {
        super(r1, r2);
        s(r2);
    }

    public SelectLanguageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        s(r2);
    }

    public static /* synthetic */ void r(SelectLanguageView r0, RadioGroup r1, int r2) {
        r0.u(r1, r2);
    }

    private /* synthetic */ void u(RadioGroup r1, int r2) {
        if (r2 != R.id.lang_en) goto L7;
        a r3 = this.a;
        LanguageType r4 = LanguageType.EN;
    L5:
        r3.a(r4);
        return;
    L7:
        if (r2 != R.id.lang_hindi) goto L10;
        r3 = this.a;
        r4 = LanguageType.HINDI;
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void s(@Nullable AttributeSet r3) {
        View.inflate(getContext(), R.layout.login_select_lanague, this);
        setOrientation(1);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        RadioGroup r4 = (RadioGroup) findViewById(R.id.radio_group);
        if (e0.d() == false) goto L7;
        int r0 = R.id.lang_hindi;
    L5:
        r4.check(r0);
    L9:
        r4.setOnCheckedChangeListener(new g(this));
        return;
    L7:
        if (e0.c() == false) goto L9;
        r0 = R.id.lang_en;
        goto L5
    }

    public void setLanguageSelectListener(a r1) {
        this.a = r1;
    }
}
