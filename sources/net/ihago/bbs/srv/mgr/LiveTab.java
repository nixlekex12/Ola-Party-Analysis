package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LiveTab extends AndroidMessage<LiveTab, Builder> {
    public static final ProtoAdapter<LiveTab> ADAPTER = null;
    public static final Parcelable.Creator<LiveTab> CREATOR = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Channel#ADAPTER", tag = 3)
    public final Channel channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<LiveTab, Builder> {
        public Channel channel;
        public String title;
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LiveTab build() {
            return new LiveTab(this.title, this.user, this.channel, super.buildUnknownFields());
        }

        public Builder channel(Channel r1) {
            this.channel = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LiveTab> r0 = ProtoAdapter.newMessageAdapter(LiveTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public LiveTab(String r2, UserInfo r3, Channel r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public LiveTab(String r2, UserInfo r3, Channel r4, ByteString r5) {
        super(ADAPTER, r5);
        this.title = r2;
        this.user = r3;
        this.channel = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LiveTab) == true) goto L8;
        return false;
    L8:
        LiveTab r6 = (LiveTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.title, r6.title) == false) goto L17;
        if (Internal.equals(this.user, r6.user) == false) goto L17;
        if (Internal.equals(this.channel, r6.channel) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.user;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Channel r9 = this.channel;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.title = this.title;
        r0.user = this.user;
        r0.channel = this.channel;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
