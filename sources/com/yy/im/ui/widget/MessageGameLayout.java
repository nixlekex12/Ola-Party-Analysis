package com.yy.im.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.im.ui.widget.overScroll.NewGameListLayout;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class MessageGameLayout extends YYRelativeLayout implements GameInviteLayout.d, com.yy.im.interfaces.a, View.OnClickListener {
    private NewGameListLayout a;
    private GameInviteLayout b;
    private GameInviteContainer c;
    private View d;
    private YYImageView f;
    private ProgressBar g;
    private boolean h;
    private b i;
    private a j;
    private boolean k;
    private int[] l;
    private int[] m;
    private Map<String, Object> n;

    public interface a {
        void V();
    }

    public interface b {
        void a(int r1, boolean r2, GameInfo r3, String r4, boolean r5);

        void b();

        void c(GameInfo r1, int r2, int r3, int r4, boolean r5);
    }

    public interface c {
        void a(int r1);
    }

    public MessageGameLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MessageGameLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.m = new int[2];
        this.n = new HashMap();
        View.inflate(r1, R.layout.im_new_message_game_layout, this);
        this.a = (NewGameListLayout) findViewById(R.id.new_game_list_layout);
        this.f = (YYImageView) findViewById(R.id.loading_iv);
        ProgressBar r4 = (ProgressBar) findViewById(R.id.loading_pb);
        this.g = r4;
        r4.setIndeterminateDrawable(getResources().getDrawable(R.drawable.im_get_game_list_loading_pb));
        View r5 = findViewById(R.id.game_empty_refresh_layout);
        this.d = r5;
        r5.setOnClickListener(this);
        setClipChildren(false);
    }

    @NonNull
    private int[] S(View r4) {
        int[] r1 = new int[2];
        if (r4 != null) goto L5;
        return r1;
    L5:
        r4.getLocationInWindow(r1);
        m.l("MessageGameLayout", "location1 = %d, location2 = %d", new Object[]{Integer.valueOf(r1[0]), Integer.valueOf(r1[1])});
        return r1;
    }

    private void T() {
        this.f.setVisibility(8);
        this.g.setVisibility(0);
    }

    private void U(int r4) {
        if (this.l != null) goto L5;
        int[] r0 = S(this);
        this.l = r0;
        r0[0] = 0;
    L5:
        this.m = new int[]{0, r4 + this.l[1]};
    }

    private View getGameListView() {
        return this.a;
    }

    @Override // com.yy.im.interfaces.a
    public void N(GameInfo r7, int r8, int r9, int r10) {
        b r0 = this.i;
        if (r0 == null) goto L10;
        NewGameListLayout r1 = this.a;
        if (r1 == null) goto L7;
        boolean r5 = r1.C(r7);
    L8:
        r0.c(r7, r8, r9, r10, r5);
        return;
    L7:
        r5 = false;
        goto L8
    }

    public Map<String, Object> getExtendInfo() {
        return this.n;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 == this.d) goto L5;
        return;
    L5:
        if (this.h == false) goto L7;
        return;
    L7:
        this.h = true;
        T();
        a r3 = this.j;
        if (r3 == null) goto L12;
        r3.V();
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        U(r2);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        GameInviteContainer r3 = this.c;
        if (r3 == null) goto L6;
        r3.setVisibility(r2);
        return;
    }

    public void setClickToGetGameListListener(a r1) {
        this.j = r1;
    }

    public void setDrawerGameList(List<GameInfo> r2) {
        NewGameListLayout r0 = this.a;
        if (r0 == null) goto L6;
        r0.setDrawerGameList(r2);
        return;
    }

    public void setGameOperateListener(b r2) {
        this.i = r2;
        this.b.setGameOperateListener(r2);
    }

    public void setJoinGame(String r2) {
        this.b.setJoinGame(r2);
    }

    public void setViewClickShow(boolean r1) {
        this.k = r1;
    }

    @Override // com.yy.im.ui.widget.GameInviteLayout.d
    public void u() {
        if (g.t == true) goto L5;
    L8:
        this.b.A(false);
    L9:
        this.a.D(true);
        return;
    L5:
        if (this.k == true) goto L8;
        this.b.A(true);
        goto L9
    }
}
