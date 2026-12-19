package ikxd.msg;

import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PullMsgReq extends AndroidMessage<PullMsgReq, Builder> {
    public static final ProtoAdapter<PullMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<PullMsgReq> CREATOR = null;
    public static final Long DEFAULT_PULL_TYPE = null;
    public static final String DEFAULT_SEQ = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long pull_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> tags;

    public static final class Builder extends Message.Builder<PullMsgReq, Builder> {
        public long pull_type;
        public String seq;
        public List<String> tag;
        public List<String> tags;

        public Builder() {
            this.tag = Internal.newMutableList();
            this.tags = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullMsgReq build() {
            return new PullMsgReq(this.seq, this.tag, Long.valueOf(this.pull_type), this.tags, super.buildUnknownFields());
        }

        public Builder pull_type(Long r3) {
            this.pull_type = r3.longValue();
            return this;
        }

        public Builder seq(String r1) {
            this.seq = r1;
            return this;
        }

        public Builder tag(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag = r1;
            return this;
        }

        public Builder tags(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullMsgReq> r0 = ProtoAdapter.newMessageAdapter(PullMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PULL_TYPE = 0L;
    }

    public PullMsgReq(String r7, List<String> r8, Long r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PullMsgReq(String r2, List<String> r3, Long r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.seq = r2;
        this.tag = Internal.immutableCopyOf(RemoteMessageConst.Notification.TAG, r3);
        this.pull_type = r4;
        this.tags = Internal.immutableCopyOf("tags", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullMsgReq) == true) goto L8;
        return false;
    L8:
        PullMsgReq r6 = (PullMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.seq, r6.seq) == false) goto L19;
        if (this.tag.equals(r6.tag) == false) goto L19;
        if (Internal.equals(this.pull_type, r6.pull_type) == false) goto L19;
        if (this.tags.equals(r6.tags) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.seq;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.tag.hashCode()) * 37;
        Long r6 = this.pull_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.tags.hashCode();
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
        r0.seq = this.seq;
        r0.tag = Internal.copyOf(this.tag);
        r0.pull_type = this.pull_type.longValue();
        r0.tags = Internal.copyOf(this.tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
