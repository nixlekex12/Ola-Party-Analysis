package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UnsealMsg extends AndroidMessage<UnsealMsg, Builder> {
    public static final ProtoAdapter<UnsealMsg> ADAPTER = null;
    public static final Parcelable.Creator<UnsealMsg> CREATOR = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    public static final class Builder extends Message.Builder<UnsealMsg, Builder> {
        public List<String> content;
        public String title;

        public Builder() {
            this.content = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UnsealMsg build() {
            return new UnsealMsg(this.title, this.content, super.buildUnknownFields());
        }

        public Builder content(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.content = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UnsealMsg> r0 = ProtoAdapter.newMessageAdapter(UnsealMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UnsealMsg(String r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UnsealMsg(String r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.title = r2;
        this.content = Internal.immutableCopyOf(RemoteMessageConst.Notification.CONTENT, r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UnsealMsg) == true) goto L8;
        return false;
    L8:
        UnsealMsg r6 = (UnsealMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.title, r6.title) == false) goto L15;
        if (this.content.equals(r6.content) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.content.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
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
        r0.content = Internal.copyOf(this.content);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
