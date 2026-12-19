package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MemberLvConf extends AndroidMessage<MemberLvConf, Builder> {
    public static final ProtoAdapter<MemberLvConf> ADAPTER = null;
    public static final Parcelable.Creator<MemberLvConf> CREATOR = null;
    public static final String DEFAULT_BACKGROUND_URL = "";
    public static final String DEFAULT_ICON = "";
    public static final Integer DEFAULT_LV = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String background_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final Map<String, String> names;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long score;

    public static final class Builder extends Message.Builder<MemberLvConf, Builder> {
        public String background_url;
        public String icon;
        public int lv;
        public String name;
        public Map<String, String> names;
        public long score;

        public Builder() {
            this.names = Internal.newMutableMap();
        }

        public Builder background_url(String r1) {
            this.background_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MemberLvConf build() {
            return new MemberLvConf(Integer.valueOf(this.lv), Long.valueOf(this.score), this.icon, this.name, this.background_url, this.names, super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder names(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.names = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MemberLvConf> r0 = ProtoAdapter.newMessageAdapter(MemberLvConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
        DEFAULT_SCORE = 0L;
    }

    public MemberLvConf(Integer r9, Long r10, String r11, String r12, String r13, Map<String, String> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public MemberLvConf(Integer r2, Long r3, String r4, String r5, String r6, Map<String, String> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.lv = r2;
        this.score = r3;
        this.icon = r4;
        this.name = r5;
        this.background_url = r6;
        this.names = Internal.immutableCopyOf("names", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MemberLvConf) == true) goto L8;
        return false;
    L8:
        MemberLvConf r6 = (MemberLvConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.lv, r6.lv) == false) goto L23;
        if (Internal.equals(this.score, r6.score) == false) goto L23;
        if (Internal.equals(this.icon, r6.icon) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.background_url, r6.background_url) == false) goto L23;
        if (this.names.equals(r6.names) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.background_url;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.names.hashCode();
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.lv = this.lv.intValue();
        r0.score = this.score.longValue();
        r0.icon = this.icon;
        r0.name = this.name;
        r0.background_url = this.background_url;
        r0.names = Internal.copyOf(this.names);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
