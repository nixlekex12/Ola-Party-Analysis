package net.ihago.im.srv.limited;

import android.os.Parcelable;
import biz.IMMsgItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final String DEFAULT_GROUP_ID = "";
    public static final Integer DEFAULT_GROUP_TYPE = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer group_type;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "biz.IMMsgItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<IMMsgItem> msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        public String group_id;
        public int group_type;
        public Header header;
        public List<IMMsgItem> msg;
        public int uri;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
            this.msg = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this.header, Integer.valueOf(this.uri), this.uris, Integer.valueOf(this.group_type), this.group_id, this.msg, super.buildUnknownFields());
        }

        public Builder group_id(String r1) {
            this.group_id = r1;
            return this;
        }

        public Builder group_type(Integer r1) {
            this.group_type = r1.intValue();
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder msg(List<IMMsgItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.msg = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
        DEFAULT_GROUP_TYPE = 0;
    }

    public Notify(Header r9, Integer r10, List<Integer> r11, Integer r12, String r13, List<IMMsgItem> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Notify(Header r2, Integer r3, List<Integer> r4, Integer r5, String r6, List<IMMsgItem> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.header = r2;
        this.uri = r3;
        this.uris = Internal.immutableCopyOf("uris", r4);
        this.group_type = r5;
        this.group_id = r6;
        this.msg = Internal.immutableCopyOf(RemoteMessageConst.MessageBody.MSG, r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (this.uris.equals(r6.uris) == false) goto L23;
        if (Internal.equals(this.group_type, r6.group_type) == false) goto L23;
        if (Internal.equals(this.group_id, r6.group_id) == false) goto L23;
        if (this.msg.equals(r6.msg) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.uris.hashCode()) * 37;
        Integer r9 = this.group_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.group_id;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.msg.hashCode();
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.uri = this.uri.intValue();
        r0.uris = Internal.copyOf(this.uris);
        r0.group_type = this.group_type.intValue();
        r0.group_id = this.group_id;
        r0.msg = Internal.copyOf(this.msg);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
