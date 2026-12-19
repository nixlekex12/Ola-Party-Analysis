package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MgrTab extends AndroidMessage<MgrTab, Builder> {
    public static final ProtoAdapter<MgrTab> ADAPTER = null;
    public static final Parcelable.Creator<MgrTab> CREATOR = null;
    public static final Long DEFAULT_ADD_TIME = null;
    public static final String DEFAULT_DETAIL = "";
    public static final String DEFAULT_EDITER = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_STATUS = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final Long DEFAULT_WEIGHT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long add_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> apps;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> card_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String editer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> langs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public final List<String> regions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long weight;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 7)
    public final List<Long> white_list;

    public static final class Builder extends Message.Builder<MgrTab, Builder> {
        public long add_time;
        public List<String> apps;
        public List<Long> card_ids;
        public String detail;
        public String editer;
        public Map<String, String> langs;
        public String name;
        public List<String> regions;
        public int status;
        public long tab_id;
        public long update_time;
        public long weight;
        public List<Long> white_list;

        public Builder() {
            this.langs = Internal.newMutableMap();
            this.apps = Internal.newMutableList();
            this.regions = Internal.newMutableList();
            this.white_list = Internal.newMutableList();
            this.card_ids = Internal.newMutableList();
        }

        public Builder add_time(Long r3) {
            this.add_time = r3.longValue();
            return this;
        }

        public Builder apps(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.apps = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrTab build() {
            return new MgrTab(Long.valueOf(this.tab_id), this.name, this.langs, this.apps, Integer.valueOf(this.status), this.regions, this.white_list, this.card_ids, Long.valueOf(this.weight), this.editer, this.detail, Long.valueOf(this.add_time), Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder card_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.card_ids = r1;
            return this;
        }

        public Builder detail(String r1) {
            this.detail = r1;
            return this;
        }

        public Builder editer(String r1) {
            this.editer = r1;
            return this;
        }

        public Builder langs(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.langs = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder regions(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.regions = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder weight(Long r3) {
            this.weight = r3.longValue();
            return this;
        }

        public Builder white_list(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.white_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MgrTab> r0 = ProtoAdapter.newMessageAdapter(MgrTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
        DEFAULT_STATUS = 0;
        DEFAULT_WEIGHT = 0L;
        DEFAULT_ADD_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public MgrTab(Long r16, String r17, Map<String, String> r18, List<String> r19, Integer r20, List<String> r21, List<Long> r22, List<Long> r23, Long r24, String r25, String r26, Long r27, Long r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public MgrTab(Long r2, String r3, Map<String, String> r4, List<String> r5, Integer r6, List<String> r7, List<Long> r8, List<Long> r9, Long r10, String r11, String r12, Long r13, Long r14, ByteString r15) {
        super(ADAPTER, r15);
        this.tab_id = r2;
        this.name = r3;
        this.langs = Internal.immutableCopyOf("langs", r4);
        this.apps = Internal.immutableCopyOf("apps", r5);
        this.status = r6;
        this.regions = Internal.immutableCopyOf("regions", r7);
        this.white_list = Internal.immutableCopyOf("white_list", r8);
        this.card_ids = Internal.immutableCopyOf("card_ids", r9);
        this.weight = r10;
        this.editer = r11;
        this.detail = r12;
        this.add_time = r13;
        this.update_time = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MgrTab) == true) goto L8;
        return false;
    L8:
        MgrTab r6 = (MgrTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L37;
        if (Internal.equals(this.name, r6.name) == false) goto L37;
        if (this.langs.equals(r6.langs) == false) goto L37;
        if (this.apps.equals(r6.apps) == false) goto L37;
        if (Internal.equals(this.status, r6.status) == false) goto L37;
        if (this.regions.equals(r6.regions) == false) goto L37;
        if (this.white_list.equals(r6.white_list) == false) goto L37;
        if (this.card_ids.equals(r6.card_ids) == false) goto L37;
        if (Internal.equals(this.weight, r6.weight) == false) goto L37;
        if (Internal.equals(this.editer, r6.editer) == false) goto L37;
        if (Internal.equals(this.detail, r6.detail) == false) goto L37;
        if (Internal.equals(this.add_time, r6.add_time) == false) goto L37;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.langs.hashCode()) * 37) + this.apps.hashCode()) * 37;
        Integer r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((((r8 + r10) * 37) + this.regions.hashCode()) * 37) + this.white_list.hashCode()) * 37) + this.card_ids.hashCode()) * 37;
        Long r12 = this.weight;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.editer;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.detail;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.add_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.update_time;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tab_id = this.tab_id.longValue();
        r0.name = this.name;
        r0.langs = Internal.copyOf(this.langs);
        r0.apps = Internal.copyOf(this.apps);
        r0.status = this.status.intValue();
        r0.regions = Internal.copyOf(this.regions);
        r0.white_list = Internal.copyOf(this.white_list);
        r0.card_ids = Internal.copyOf(this.card_ids);
        r0.weight = this.weight.longValue();
        r0.editer = this.editer;
        r0.detail = this.detail;
        r0.add_time = this.add_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
