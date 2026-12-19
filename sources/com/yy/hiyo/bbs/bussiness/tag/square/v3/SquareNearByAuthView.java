package com.yy.hiyo.bbs.bussiness.tag.square.v3;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public class SquareNearByAuthView extends YYRelativeLayout {
    private YYTextView a;
    private YYTextView b;
    private YYTextView c;
    private RoundImageView d;
    private b f;
    private int g;

    class a implements View.OnClickListener {
        final /* synthetic */ SquareNearByAuthView a;

        a(SquareNearByAuthView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (SquareNearByAuthView.T(this.a) != (-1)) goto L5;
            return;
        L5:
            if (SquareNearByAuthView.U(this.a) == null) goto L9;
            SquareNearByAuthView.U(this.a).a(SquareNearByAuthView.T(this.a));
            return;
        }
    }

    public interface b {
        void a(int r1);
    }

    public SquareNearByAuthView(Context r1) {
        super(r1);
        this.g = -1;
        init();
    }

    public SquareNearByAuthView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.g = -1;
        init();
    }

    public SquareNearByAuthView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.g = -1;
        init();
    }

    public static /* synthetic */ void S(View r0) {
        V(r0);
    }

    static /* synthetic */ int T(SquareNearByAuthView r0) {
        return r0.g;
    }

    static /* synthetic */ b U(SquareNearByAuthView r0) {
        return r0.f;
    }

    private static /* synthetic */ void V(View r0) {
    }

    private void init() {
        View.inflate(getContext(), R.layout.layout_square_nearby_empty, this);
        this.d = (RoundImageView) findViewById(R.id.lsne_logo);
        this.a = (YYTextView) findViewById(R.id.lsne_text);
        this.c = (YYTextView) findViewById(R.id.lsne_open);
        this.b = (YYTextView) findViewById(R.id.lsne_text2);
        setOnClickListener(new h());
        this.c.setOnClickListener(new a(this));
    }

    public void W(int r7) {
        this.g = r7;
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        com.yy.base.imageloader.g.Q(this.d, r0.avatar);
        int r1 = R.string.no_location_permission_to_square;
        if (r7 != 1) goto L5;
        this.b.setVisibility(8);
        this.c.setText(R.string.tips_discover_open_location_auth);
        YYTextView r8 = this.a;
    L19:
        r8.setText(r1);
        return;
    L5:
        if (r7 != 2) goto L7;
        this.b.setVisibility(8);
        this.c.setText(R.string.tips_discover_open_hide_location);
        this.a.setText(R.string.hide_location_in_square);
        return;
    L7:
        if (r7 == 3) goto L16;
        r1 = R.string.open_location_switch;
        if (r7 != 4) goto L11;
        this.a.setText(R.string.no_location_switch_in_square);
        this.b.setVisibility(0);
        this.b.setText(R.string.discover_tips_four);
    L15:
        r8 = this.c;
        goto L19
    L11:
        if (r7 != 5) goto L23;
        this.a.setText(R.string.no_location_switch_in_square);
        this.b.setVisibility(8);
        goto L15
    L23:
        return;
    L16:
        this.b.setVisibility(0);
        this.c.setText(R.string.tips_discover_open_location_auth);
        this.a.setText(R.string.no_location_permission_to_square);
        this.b.setText(R.string.discover_tips_four);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setAuthActionListener(b r1) {
        this.f = r1;
    }
}
