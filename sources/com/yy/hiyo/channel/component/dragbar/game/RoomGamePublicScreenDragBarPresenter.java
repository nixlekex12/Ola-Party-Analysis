package com.yy.hiyo.channel.component.dragbar.game;

import android.transition.ChangeBounds;
import com.live.party.R;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class RoomGamePublicScreenDragBarPresenter extends PublicScreenDragBarPresenter {
    public RoomGamePublicScreenDragBarPresenter() {
    }

    @Override // com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter
    protected void Cf(boolean r1) {
        if (r1 == false) goto L4;
        return;
    L4:
        if (isDestroyed() == true) goto L8;
        ((RoomGamePublicScreenBgPresenter) getPresenter(RoomGamePublicScreenBgPresenter.class)).jf();
        return;
    }

    @Override // com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter
    protected void qf(@NotNull ChangeBounds r3) {
        Intrinsics.checkNotNullParameter(r3, "changeBounds");
        super.qf(r3);
        r3.addTarget(bf().o().findViewById(R.id.publicScreenBgHolder));
    }

    @Override // com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter
    protected void tf() {
        super.tf();
        ((RoomGamePublicScreenBgPresenter) getPresenter(RoomGamePublicScreenBgPresenter.class)).lf(false);
    }

    @Override // com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter
    protected void uf() {
        super.uf();
        ((RoomGamePublicScreenBgPresenter) getPresenter(RoomGamePublicScreenBgPresenter.class)).lf(true);
    }
}
