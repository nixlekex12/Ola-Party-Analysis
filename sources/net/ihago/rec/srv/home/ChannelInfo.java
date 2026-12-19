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
public final class ChannelInfo extends AndroidMessage<ChannelInfo, Builder> {
    public static final ProtoAdapter<ChannelInfo> ADAPTER = null;
    public static final Parcelable.Creator<ChannelInfo> CREATOR = null;
    public static final Integer DEFAULT_CCOUNT = null;
    public static final Integer DEFAULT_CHANTAGID = null;
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_OWNER = null;
    public static final Integer DEFAULT_PCOUNT = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer CCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer ChanTagID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 8)
    public final List<String> Female_avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String ID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public final List<String> Male_avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String Name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long Owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer PCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String URL;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ChannelInfo, Builder> {
        public int CCount;
        public int ChanTagID;
        public List<String> Female_avatars;
        public String ID;
        public List<String> Male_avatars;
        public String Name;
        public long Owner;
        public int PCount;
        public String URL;

        public Builder() {
            this.Male_avatars = Internal.newMutableList();
            this.Female_avatars = Internal.newMutableList();
        }

        public Builder CCount(Integer r1) {
            this.CCount = r1.intValue();
            return this;
        }

        public Builder ChanTagID(Integer r1) {
            this.ChanTagID = r1.intValue();
            return this;
        }

        public Builder Female_avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.Female_avatars = r1;
            return this;
        }

        public Builder ID(String r1) {
            this.ID = r1;
            return this;
        }

        public Builder Male_avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.Male_avatars = r1;
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        public Builder Owner(Long r3) {
            this.Owner = r3.longValue();
            return this;
        }

        public Builder PCount(Integer r1) {
            this.PCount = r1.intValue();
            return this;
        }

        public Builder URL(String r1) {
            this.URL = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelInfo build() {
            return new ChannelInfo(this.ID, Long.valueOf(this.Owner), this.URL, this.Name, Integer.valueOf(this.PCount), Integer.valueOf(this.ChanTagID), this.Male_avatars, this.Female_avatars, Integer.valueOf(this.CCount), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ChannelInfo> r0 = ProtoAdapter.newMessageAdapter(ChannelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_PCOUNT = 0;
        DEFAULT_CHANTAGID = 0;
        DEFAULT_CCOUNT = 0;
    }

    public ChannelInfo(String r12, Long r13, String r14, String r15, Integer r16, Integer r17, List<String> r18, List<String> r19, Integer r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public ChannelInfo(String r2, Long r3, String r4, String r5, Integer r6, Integer r7, List<String> r8, List<String> r9, Integer r10, ByteString r11) {
        super(ADAPTER, r11);
        this.ID = r2;
        this.Owner = r3;
        this.URL = r4;
        this.Name = r5;
        this.PCount = r6;
        this.ChanTagID = r7;
        this.Male_avatars = Internal.immutableCopyOf("Male_avatars", r8);
        this.Female_avatars = Internal.immutableCopyOf("Female_avatars", r9);
        this.CCount = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelInfo) == true) goto L8;
        return false;
    L8:
        ChannelInfo r6 = (ChannelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.ID, r6.ID) == false) goto L29;
        if (Internal.equals(this.Owner, r6.Owner) == false) goto L29;
        if (Internal.equals(this.URL, r6.URL) == false) goto L29;
        if (Internal.equals(this.Name, r6.Name) == false) goto L29;
        if (Internal.equals(this.PCount, r6.PCount) == false) goto L29;
        if (Internal.equals(this.ChanTagID, r6.ChanTagID) == false) goto L29;
        if (this.Male_avatars.equals(r6.Male_avatars) == false) goto L29;
        if (this.Female_avatars.equals(r6.Female_avatars) == false) goto L29;
        if (Internal.equals(this.CCount, r6.CCount) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.ID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.Owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.URL;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.Name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.PCount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.ChanTagID;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((((r17 + r19) * 37) + this.Male_avatars.hashCode()) * 37) + this.Female_avatars.hashCode()) * 37;
        Integer r21 = this.CCount;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.ID = this.ID;
        r0.Owner = this.Owner.longValue();
        r0.URL = this.URL;
        r0.Name = this.Name;
        r0.PCount = this.PCount.intValue();
        r0.ChanTagID = this.ChanTagID.intValue();
        r0.Male_avatars = Internal.copyOf(this.Male_avatars);
        r0.Female_avatars = Internal.copyOf(this.Female_avatars);
        r0.CCount = this.CCount.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
