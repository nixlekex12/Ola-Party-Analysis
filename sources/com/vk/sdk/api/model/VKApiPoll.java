package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiPoll extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiPoll> CREATOR;
    public int answer_id;
    public VKList<Answer> answers;
    public long created;
    public int id;
    public int owner_id;
    public String question;
    public int votes;

    public static final class Answer extends VKApiModel implements com.vk.sdk.api.model.a {
        public static Parcelable.Creator<Answer> CREATOR;
        public int id;
        public double rate;
        public String text;
        public int votes;

        static class a implements Parcelable.Creator<Answer> {
            a() {
            }

            public Answer a(Parcel r2) {
                return new Answer(r2);
            }

            public Answer[] b(int r1) {
                return new Answer[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Answer createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Answer[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        public Answer(Parcel r3) {
            this.id = r3.readInt();
            this.text = r3.readString();
            this.votes = r3.readInt();
            this.rate = r3.readDouble();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.vk.sdk.api.model.a
        public int getId() {
            return this.id;
        }

        @Override // com.vk.sdk.api.model.VKApiModel
        public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
            return parse(r1);
        }

        @Override // com.vk.sdk.api.model.VKApiModel
        public Answer parse(JSONObject r3) {
            this.id = r3.optInt("id");
            this.text = r3.optString("text");
            this.votes = r3.optInt("votes");
            this.rate = r3.optDouble("rate");
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            r3.writeInt(this.id);
            r3.writeString(this.text);
            r3.writeInt(this.votes);
            r3.writeDouble(this.rate);
        }
    }

    static class a implements Parcelable.Creator<VKApiPoll> {
        a() {
        }

        public VKApiPoll a(Parcel r2) {
            return new VKApiPoll(r2);
        }

        public VKApiPoll[] b(int r1) {
            return new VKApiPoll[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPoll createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPoll[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiPoll() {
    }

    public VKApiPoll(Parcel r3) {
        this.id = r3.readInt();
        this.owner_id = r3.readInt();
        this.created = r3.readLong();
        this.question = r3.readString();
        this.votes = r3.readInt();
        this.answer_id = r3.readInt();
        this.answers = (VKList) r3.readParcelable(VKList.class.getClassLoader());
    }

    public VKApiPoll(JSONObject r1) throws JSONException {
        parse(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment, com.vk.sdk.api.model.a
    public int getId() {
        return this.id;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public String getType() {
        return "poll";
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiPoll parse(JSONObject r3) {
        this.id = r3.optInt("id");
        this.owner_id = r3.optInt("owner_id");
        this.created = r3.optLong("created");
        this.question = r3.optString("question");
        this.votes = r3.optInt("votes");
        this.answer_id = r3.optInt("answer_id");
        this.answers = new VKList(r3.optJSONArray("answers"), Answer.class);
        return this;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeInt(this.owner_id);
        r3.writeLong(this.created);
        r3.writeString(this.question);
        r3.writeInt(this.votes);
        r3.writeInt(this.answer_id);
        r3.writeParcelable(this.answers, r4);
    }
}
