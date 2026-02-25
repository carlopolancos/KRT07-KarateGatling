package examples.users;

import com.intuit.karate.junit5.Karate;

class UsersRunner {
//    
//    @Karate.Test
//    Karate testUsers() {
//        return Karate.run("users").relativeTo(getClass());
//    }   
    
//    @Karate.Test
//    Karate testTags() {
//        return Karate.run("users").tags("@tags").relativeTo(getClass());
//    }
	
	  @Karate.Test
	    Karate testSystemProperty() {
	        return Karate.run("classpath:examples/users/users.feature")
	                .tags("@tags")
	                .karateEnv("e2e")
	                .systemProperty("foo", "bar");
	    }
    

}
