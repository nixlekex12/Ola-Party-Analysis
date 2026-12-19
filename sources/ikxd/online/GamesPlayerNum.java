package ikxd.online;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GamesPlayerNum extends AndroidMessage<GamesPlayerNum, Builder> {
    public static final ProtoAdapter<GamesPlayerNum> ADAPTER = null;
    public static final Parcelable.Creator<GamesPlayerNum> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Integer DEFAULT_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer num;

    public static final class Builder extends Message.Builder<GamesPlayerNum, Builder> {
        public String gid;
        public int num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GamesPlayerNum build() {
            return new GamesPlayerNum(this.gid, Integer.valueOf(this.num), super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder num(Integer r1) {
            this.num = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GamesPlayerNum> r0 = ProtoAdapter.newMessageAdapter(GamesPlayerNum.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NUM = 0;
    }

    public GamesPlayerNum(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GamesPlayerNum(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.gid = r2;
        this.num = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GamesPlayerNum) == true) goto L8;
        return false;
    L8:
        GamesPlayerNum r6 = (GamesPlayerNum) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L15;
        if (Internal.equals(this.num, r6.num) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.num;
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
        r0.gid = this.gid;
        r0.num = this.num.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
