package br.com.realizecfi.orbi.base.datasource.DB;

import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import org.bson.Document;

public class MongoServiceDB extends ConnectionMongoDB {

    private static final String COLLECTION_CARDS_PASSWORD_DETAILS = "passwordDetails";
    private static final String FIELD_ORBI_ACCOUNT_ID = "orbi_account_id";
    private static final String TWO_DOTS = ":";
    private PropertiesUtil propertiesUtil;
    private final Document filter;

    public MongoServiceDB() {
        propertiesUtil = new PropertiesUtil();
        filter = new Document();
        db = "orbi-cards-manager";
        connectionString = "mongodb://" + propertiesUtil.getPropertyByName("orbi.db.users.service.user")
                + TWO_DOTS + propertiesUtil.getPropertyByNameBase64("orbi.db.users.service.password")
                + "@" + propertiesUtil.getPropertyByName("orbi.db.users.service.baseURI")
                + TWO_DOTS + propertiesUtil.getPropertyByName("orbi.db.users.service.port")
                + "/?authSource=admin&readPreference=primary&appname=MongoDB%20Compass&ssl=false";
        openMongoConnection();
    }

    public void deleteDocumentChangedPasswordAccontByID(String orbiAccountId) {
        collection = mongoDB.getCollection(COLLECTION_CARDS_PASSWORD_DETAILS);
        filter.put(FIELD_ORBI_ACCOUNT_ID, orbiAccountId);
        collection.deleteMany(filter);
        closeMongoConnection();
    }

    public void clearClientIdentityToken(String deviceID) {
        collection = mongoDB.getCollection("identity-token");
        filter.put("deviceId", deviceID);
        collection.deleteOne(filter);
        closeMongoConnection();
    }
}
