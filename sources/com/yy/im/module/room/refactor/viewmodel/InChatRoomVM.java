package com.yy.im.module.room.refactor.viewmodel;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.chatim.ui.MsgWindow;
import com.yy.im.module.room.inchannel.InChannelPresenter;
import com.yy.im.ui.widget.PlaceHolderView;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class InChatRoomVM extends IMViewModel {

    @Nullable
    private InChannelPresenter f;

    @NotNull
    private final com.yy.im.module.room.lifecycle.b g;

    public InChatRoomVM() {
        this.g = new com.yy.im.module.room.lifecycle.b();
    }

    public final void bf(@Nullable PlaceHolderView r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (getMvpContext().Q().A() == false) goto L8;
        return;
    L8:
        if (this.f != null) goto L11;
        this.f = new InChannelPresenter(r5, Ye(), this.g);
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onLeaveRoom() {
        this.f = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        MsgWindow r0 = getMvpContext().m();
        if (r0 == null) goto L6;
        this.g.onWindowShown(r0);
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onWindowAttach() {
        MsgWindow r0 = getMvpContext().m();
        if (r0 == null) goto L6;
        this.g.onWindowAttach(r0);
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onWindowDetach() {
        MsgWindow r0 = getMvpContext().m();
        if (r0 == null) goto L6;
        this.g.onWindowDetach(r0);
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onWindowHidden() {
        MsgWindow r0 = getMvpContext().m();
        if (r0 == null) goto L6;
        this.g.onWindowHidden(r0);
        return;
    }
}
