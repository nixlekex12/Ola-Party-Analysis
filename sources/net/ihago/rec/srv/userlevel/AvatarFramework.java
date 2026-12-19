package net.ihago.rec.srv.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AvatarFramework extends AndroidMessage<AvatarFramework, Builder> {
    public static final ProtoAdapter<AvatarFramework> ADAPTER = null;
    public static final Parcelable.Creator<AvatarFramework> CREATOR = null;
    public static final Integer DEFAULT_GETTING_LEVEL = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_VALID_DAY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer getting_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer valid_day;

    public static final class Builder extends Message.Builder<AvatarFramework, Builder> {
        public int getting_level;
        public String icon_url;
        public String name;
        public int valid_day;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AvatarFramework build() {
            return new AvatarFramework(this.icon_url, Integer.valueOf(this.getting_level), this.name, Integer.valueOf(this.valid_day), super.buildUnknownFields());
        }

        public Builder getting_level(Integer r1) {
            this.getting_level = r1.intValue();
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder valid_day(Integer r1) {
            this.valid_day = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AvatarFramework> r0 = ProtoAdapter.newMessageAdapter(AvatarFramework.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GETTING_LEVEL = 0;
        DEFAULT_VALID_DAY = 0;
    }

    public AvatarFramework(String r7, Integer r8, String r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AvatarFramework(String r2, Integer r3, String r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.icon_url = r2;
        this.getting_level = r3;
        this.name = r4;
        this.valid_day = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AvatarFramework) == true) goto L8;
        return false;
    L8:
        AvatarFramework r6 = (AvatarFramework) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L19;
        if (Internal.equals(this.getting_level, r6.getting_level) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.valid_day, r6.valid_day) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.icon_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.getting_level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.valid_day;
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
        r0.icon_url = this.icon_url;
        r0.getting_level = this.getting_level.intValue();
        r0.name = this.name;
        r0.valid_day = this.valid_day.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
