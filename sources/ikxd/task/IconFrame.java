package ikxd.task;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class IconFrame extends AndroidMessage<IconFrame, Builder> {
    public static final ProtoAdapter<IconFrame> ADAPTER = null;
    public static final Parcelable.Creator<IconFrame> CREATOR = null;
    public static final Long DEFAULT_FRAME = null;
    public static final Boolean DEFAULT_ONLYBBS = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long frame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean onlyBBS;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    public static final class Builder extends Message.Builder<IconFrame, Builder> {
        public long frame;
        public boolean onlyBBS;
        public long uid;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IconFrame build() {
            return new IconFrame(Long.valueOf(this.uid), Long.valueOf(this.frame), this.url, Boolean.valueOf(this.onlyBBS), super.buildUnknownFields());
        }

        public Builder frame(Long r3) {
            this.frame = r3.longValue();
            return this;
        }

        public Builder onlyBBS(Boolean r1) {
            this.onlyBBS = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IconFrame> r0 = ProtoAdapter.newMessageAdapter(IconFrame.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_FRAME = 0L;
        DEFAULT_ONLYBBS = Boolean.FALSE;
    }

    public IconFrame(Long r7, Long r8, String r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public IconFrame(Long r2, Long r3, String r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.frame = r3;
        this.url = r4;
        this.onlyBBS = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IconFrame) == true) goto L8;
        return false;
    L8:
        IconFrame r6 = (IconFrame) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.frame, r6.frame) == false) goto L19;
        if (Internal.equals(this.url, r6.url) == false) goto L19;
        if (Internal.equals(this.onlyBBS, r6.onlyBBS) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.frame;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.onlyBBS;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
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
        r0.uid = this.uid.longValue();
        r0.frame = this.frame.longValue();
        r0.url = this.url;
        r0.onlyBBS = this.onlyBBS.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
