package net.ihago.channel.srv.share;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ShareNotify extends AndroidMessage<ShareNotify, Builder> {
    public static final ProtoAdapter<ShareNotify> ADAPTER = null;
    public static final Parcelable.Creator<ShareNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.share.StatusSwitchNotify#ADAPTER", tag = 10)
    public final StatusSwitchNotify status_switch;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<ShareNotify, Builder> {
        public Header header;
        public StatusSwitchNotify status_switch;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ShareNotify build() {
            return new ShareNotify(this.header, this.uris, this.status_switch, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder status_switch(StatusSwitchNotify r1) {
            this.status_switch = r1;
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ShareNotify> r0 = ProtoAdapter.newMessageAdapter(ShareNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ShareNotify(Header r2, List<Integer> r3, StatusSwitchNotify r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ShareNotify(Header r2, List<Integer> r3, StatusSwitchNotify r4, ByteString r5) {
        super(ADAPTER, r5);
        this.header = r2;
        this.uris = Internal.immutableCopyOf("uris", r3);
        this.status_switch = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShareNotify) == true) goto L8;
        return false;
    L8:
        ShareNotify r6 = (ShareNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L17;
        if (this.uris.equals(r6.uris) == false) goto L17;
        if (Internal.equals(this.status_switch, r6.status_switch) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uris.hashCode()) * 37;
        StatusSwitchNotify r6 = this.status_switch;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uris = Internal.copyOf(this.uris);
        r0.status_switch = this.status_switch;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
