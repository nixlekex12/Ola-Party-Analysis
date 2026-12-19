package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PopupInfo extends AndroidMessage<PopupInfo, Builder> {
    public static final ProtoAdapter<PopupInfo> ADAPTER = null;
    public static final Parcelable.Creator<PopupInfo> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_INTERVAL_FOR_LAST = null;
    public static final Boolean DEFAULT_IS_PRE = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_PRIORITY = null;
    public static final Long DEFAULT_SHOW_RATE = null;
    public static final String DEFAULT_SUB_ID = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long interval_for_last;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_pre;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 12)
    public final List<Integer> page_types;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 6)
    public final List<Long> pre_show_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long show_rate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String sub_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer type;

    public static final class Builder extends Message.Builder<PopupInfo, Builder> {
        public String game_id;
        public String icon_url;
        public long id;
        public long interval_for_last;
        public boolean is_pre;
        public String jump_url;
        public List<Integer> page_types;
        public List<Long> pre_show_uids;
        public long priority;
        public long show_rate;
        public String sub_id;
        public int type;

        public Builder() {
            this.pre_show_uids = Internal.newMutableList();
            this.page_types = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopupInfo build() {
            return new PopupInfo(Long.valueOf(this.id), this.icon_url, this.jump_url, Boolean.valueOf(this.is_pre), Long.valueOf(this.show_rate), this.pre_show_uids, this.sub_id, Integer.valueOf(this.type), this.game_id, Long.valueOf(this.interval_for_last), Long.valueOf(this.priority), this.page_types, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder interval_for_last(Long r3) {
            this.interval_for_last = r3.longValue();
            return this;
        }

        public Builder is_pre(Boolean r1) {
            this.is_pre = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder page_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.page_types = r1;
            return this;
        }

        public Builder pre_show_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.pre_show_uids = r1;
            return this;
        }

        public Builder priority(Long r3) {
            this.priority = r3.longValue();
            return this;
        }

        public Builder show_rate(Long r3) {
            this.show_rate = r3.longValue();
            return this;
        }

        public Builder sub_id(String r1) {
            this.sub_id = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PopupInfo> r0 = ProtoAdapter.newMessageAdapter(PopupInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_IS_PRE = Boolean.FALSE;
        DEFAULT_SHOW_RATE = 0L;
        DEFAULT_TYPE = 0;
        DEFAULT_INTERVAL_FOR_LAST = 0L;
        DEFAULT_PRIORITY = 0L;
    }

    public PopupInfo(Long r15, String r16, String r17, Boolean r18, Long r19, List<Long> r20, String r21, Integer r22, String r23, Long r24, Long r25, List<Integer> r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public PopupInfo(Long r2, String r3, String r4, Boolean r5, Long r6, List<Long> r7, String r8, Integer r9, String r10, Long r11, Long r12, List<Integer> r13, ByteString r14) {
        super(ADAPTER, r14);
        this.id = r2;
        this.icon_url = r3;
        this.jump_url = r4;
        this.is_pre = r5;
        this.show_rate = r6;
        this.pre_show_uids = Internal.immutableCopyOf("pre_show_uids", r7);
        this.sub_id = r8;
        this.type = r9;
        this.game_id = r10;
        this.interval_for_last = r11;
        this.priority = r12;
        this.page_types = Internal.immutableCopyOf("page_types", r13);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopupInfo) == true) goto L8;
        return false;
    L8:
        PopupInfo r6 = (PopupInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L35;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L35;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L35;
        if (Internal.equals(this.is_pre, r6.is_pre) == false) goto L35;
        if (Internal.equals(this.show_rate, r6.show_rate) == false) goto L35;
        if (this.pre_show_uids.equals(r6.pre_show_uids) == false) goto L35;
        if (Internal.equals(this.sub_id, r6.sub_id) == false) goto L35;
        if (Internal.equals(this.type, r6.type) == false) goto L35;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L35;
        if (Internal.equals(this.interval_for_last, r6.interval_for_last) == false) goto L35;
        if (Internal.equals(this.priority, r6.priority) == false) goto L35;
        if (this.page_types.equals(r6.page_types) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.jump_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_pre;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.show_rate;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.pre_show_uids.hashCode()) * 37;
        String r18 = this.sub_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.game_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.interval_for_last;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.priority;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = ((r29 + r3) * 37) + this.page_types.hashCode();
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.icon_url = this.icon_url;
        r0.jump_url = this.jump_url;
        r0.is_pre = this.is_pre.booleanValue();
        r0.show_rate = this.show_rate.longValue();
        r0.pre_show_uids = Internal.copyOf(this.pre_show_uids);
        r0.sub_id = this.sub_id;
        r0.type = this.type.intValue();
        r0.game_id = this.game_id;
        r0.interval_for_last = this.interval_for_last.longValue();
        r0.priority = this.priority.longValue();
        r0.page_types = Internal.copyOf(this.page_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
