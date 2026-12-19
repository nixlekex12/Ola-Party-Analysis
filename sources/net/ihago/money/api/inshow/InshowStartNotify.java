package net.ihago.money.api.inshow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.money.api.usercard.SimpleCardInfo;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InshowStartNotify extends AndroidMessage<InshowStartNotify, Builder> {
    public static final ProtoAdapter<InshowStartNotify> ADAPTER = null;
    public static final Parcelable.Creator<InshowStartNotify> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_INSHOW_ID = null;
    public static final Integer DEFAULT_MEDAL_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "net.ihago.money.api.usercard.SimpleCardInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<SimpleCardInfo> cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer inshow_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer medal_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<InshowStartNotify, Builder> {
        public String avatar;
        public List<SimpleCardInfo> cards;
        public int inshow_id;
        public int medal_id;
        public String name;
        public long uid;

        public Builder() {
            this.cards = Internal.newMutableList();
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InshowStartNotify build() {
            return new InshowStartNotify(Long.valueOf(this.uid), this.name, this.avatar, Integer.valueOf(this.inshow_id), Integer.valueOf(this.medal_id), this.cards, super.buildUnknownFields());
        }

        public Builder cards(List<SimpleCardInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cards = r1;
            return this;
        }

        public Builder inshow_id(Integer r1) {
            this.inshow_id = r1.intValue();
            return this;
        }

        public Builder medal_id(Integer r1) {
            this.medal_id = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InshowStartNotify> r0 = ProtoAdapter.newMessageAdapter(InshowStartNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_INSHOW_ID = 0;
        DEFAULT_MEDAL_ID = 0;
    }

    public InshowStartNotify(Long r9, String r10, String r11, Integer r12, Integer r13, List<SimpleCardInfo> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public InshowStartNotify(Long r2, String r3, String r4, Integer r5, Integer r6, List<SimpleCardInfo> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.name = r3;
        this.avatar = r4;
        this.inshow_id = r5;
        this.medal_id = r6;
        this.cards = Internal.immutableCopyOf("cards", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InshowStartNotify) == true) goto L8;
        return false;
    L8:
        InshowStartNotify r6 = (InshowStartNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        if (Internal.equals(this.inshow_id, r6.inshow_id) == false) goto L23;
        if (Internal.equals(this.medal_id, r6.medal_id) == false) goto L23;
        if (this.cards.equals(r6.cards) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.inshow_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.medal_id;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.cards.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.name = this.name;
        r0.avatar = this.avatar;
        r0.inshow_id = this.inshow_id.intValue();
        r0.medal_id = this.medal_id.intValue();
        r0.cards = Internal.copyOf(this.cards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
