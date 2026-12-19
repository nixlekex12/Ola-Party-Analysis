package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchCard extends AndroidMessage<MatchCard, Builder> {
    public static final ProtoAdapter<MatchCard> ADAPTER = null;
    public static final Parcelable.Creator<MatchCard> CREATOR = null;
    public static final Integer DEFAULT_ABOUT_TO_EXPIRE_TIMES = null;
    public static final String DEFAULT_BACKGROUND = "";
    public static final String DEFAULT_COLOR = "";
    public static final Integer DEFAULT_FREE_TIMES = null;
    public static final Boolean DEFAULT_HAS_AUTH = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ICON_FOR_PRICE = "";
    public static final Integer DEFAULT_MATCH_TYPE = null;
    public static final Integer DEFAULT_NEXT_MATCH_PAY_TYPE = null;
    public static final Integer DEFAULT_PACKAGE_TIMES = null;
    public static final Integer DEFAULT_PRICE = null;
    public static final String DEFAULT_TITLE = "";
    public static final Integer DEFAULT_TOT_FREE_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer about_to_expire_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer free_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean has_auth;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String icon_for_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer match_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer next_match_pay_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer package_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer tot_free_times;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<MatchCard, Builder> {
        public int about_to_expire_times;
        public String background;
        public String color;
        public int free_times;
        public boolean has_auth;
        public String icon;
        public String icon_for_price;
        public int match_type;
        public int next_match_pay_type;
        public int package_times;
        public int price;
        public String title;
        public int tot_free_times;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        public Builder about_to_expire_times(Integer r1) {
            this.about_to_expire_times = r1.intValue();
            return this;
        }

        public Builder background(String r1) {
            this.background = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchCard build() {
            return new MatchCard(Integer.valueOf(this.match_type), Integer.valueOf(this.free_times), this.users, this.title, this.background, Boolean.valueOf(this.has_auth), Integer.valueOf(this.package_times), Integer.valueOf(this.about_to_expire_times), Integer.valueOf(this.price), this.icon, this.color, Integer.valueOf(this.next_match_pay_type), Integer.valueOf(this.tot_free_times), this.icon_for_price, super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder free_times(Integer r1) {
            this.free_times = r1.intValue();
            return this;
        }

        public Builder has_auth(Boolean r1) {
            this.has_auth = r1.booleanValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder icon_for_price(String r1) {
            this.icon_for_price = r1;
            return this;
        }

        public Builder match_type(Integer r1) {
            this.match_type = r1.intValue();
            return this;
        }

        public Builder next_match_pay_type(Integer r1) {
            this.next_match_pay_type = r1.intValue();
            return this;
        }

        public Builder package_times(Integer r1) {
            this.package_times = r1.intValue();
            return this;
        }

        public Builder price(Integer r1) {
            this.price = r1.intValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder tot_free_times(Integer r1) {
            this.tot_free_times = r1.intValue();
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MatchCard> r0 = ProtoAdapter.newMessageAdapter(MatchCard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MATCH_TYPE = 0;
        DEFAULT_FREE_TIMES = 0;
        DEFAULT_HAS_AUTH = Boolean.FALSE;
        DEFAULT_PACKAGE_TIMES = 0;
        DEFAULT_ABOUT_TO_EXPIRE_TIMES = 0;
        DEFAULT_PRICE = 0;
        DEFAULT_NEXT_MATCH_PAY_TYPE = 0;
        DEFAULT_TOT_FREE_TIMES = 0;
    }

    public MatchCard(Integer r17, Integer r18, List<UserInfo> r19, String r20, String r21, Boolean r22, Integer r23, Integer r24, Integer r25, String r26, String r27, Integer r28, Integer r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public MatchCard(Integer r4, Integer r5, List<UserInfo> r6, String r7, String r8, Boolean r9, Integer r10, Integer r11, Integer r12, String r13, String r14, Integer r15, Integer r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.match_type = r4;
        this.free_times = r5;
        this.users = Internal.immutableCopyOf("users", r6);
        this.title = r7;
        this.background = r8;
        this.has_auth = r9;
        this.package_times = r10;
        this.about_to_expire_times = r11;
        this.price = r12;
        this.icon = r13;
        this.color = r14;
        this.next_match_pay_type = r15;
        this.tot_free_times = r16;
        this.icon_for_price = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchCard) == true) goto L8;
        return false;
    L8:
        MatchCard r6 = (MatchCard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.match_type, r6.match_type) == false) goto L39;
        if (Internal.equals(this.free_times, r6.free_times) == false) goto L39;
        if (this.users.equals(r6.users) == false) goto L39;
        if (Internal.equals(this.title, r6.title) == false) goto L39;
        if (Internal.equals(this.background, r6.background) == false) goto L39;
        if (Internal.equals(this.has_auth, r6.has_auth) == false) goto L39;
        if (Internal.equals(this.package_times, r6.package_times) == false) goto L39;
        if (Internal.equals(this.about_to_expire_times, r6.about_to_expire_times) == false) goto L39;
        if (Internal.equals(this.price, r6.price) == false) goto L39;
        if (Internal.equals(this.icon, r6.icon) == false) goto L39;
        if (Internal.equals(this.color, r6.color) == false) goto L39;
        if (Internal.equals(this.next_match_pay_type, r6.next_match_pay_type) == false) goto L39;
        if (Internal.equals(this.tot_free_times, r6.tot_free_times) == false) goto L39;
        if (Internal.equals(this.icon_for_price, r6.icon_for_price) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.match_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.free_times;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.users.hashCode()) * 37;
        String r9 = this.title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.background;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.has_auth;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.package_times;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.about_to_expire_times;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.price;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.icon;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.color;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.next_match_pay_type;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.tot_free_times;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.icon_for_price;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.match_type = this.match_type.intValue();
        r0.free_times = this.free_times.intValue();
        r0.users = Internal.copyOf(this.users);
        r0.title = this.title;
        r0.background = this.background;
        r0.has_auth = this.has_auth.booleanValue();
        r0.package_times = this.package_times.intValue();
        r0.about_to_expire_times = this.about_to_expire_times.intValue();
        r0.price = this.price.intValue();
        r0.icon = this.icon;
        r0.color = this.color;
        r0.next_match_pay_type = this.next_match_pay_type.intValue();
        r0.tot_free_times = this.tot_free_times.intValue();
        r0.icon_for_price = this.icon_for_price;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
