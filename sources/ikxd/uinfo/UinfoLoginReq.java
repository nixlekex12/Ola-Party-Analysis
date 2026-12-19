package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UinfoLoginReq extends AndroidMessage<UinfoLoginReq, Builder> {
    public static final ProtoAdapter<UinfoLoginReq> ADAPTER = null;
    public static final Parcelable.Creator<UinfoLoginReq> CREATOR = null;
    public static final String DEFAULT_DEV = "";
    public static final String DEFAULT_LOCATION = "";
    public static final String DEFAULT_LOCATION_TUDE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String dev;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String location_tude;

    public static final class Builder extends Message.Builder<UinfoLoginReq, Builder> {
        public String dev;
        public String location;
        public String location_tude;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UinfoLoginReq build() {
            return new UinfoLoginReq(this.dev, this.location, this.location_tude, super.buildUnknownFields());
        }

        public Builder dev(String r1) {
            this.dev = r1;
            return this;
        }

        public Builder location(String r1) {
            this.location = r1;
            return this;
        }

        public Builder location_tude(String r1) {
            this.location_tude = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UinfoLoginReq> r0 = ProtoAdapter.newMessageAdapter(UinfoLoginReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UinfoLoginReq(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UinfoLoginReq(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.dev = r2;
        this.location = r3;
        this.location_tude = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoLoginReq) == true) goto L8;
        return false;
    L8:
        UinfoLoginReq r6 = (UinfoLoginReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.dev, r6.dev) == false) goto L17;
        if (Internal.equals(this.location, r6.location) == false) goto L17;
        if (Internal.equals(this.location_tude, r6.location_tude) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.dev;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.location;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.location_tude;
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
        r0.dev = this.dev;
        r0.location = this.location;
        r0.location_tude = this.location_tude;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
