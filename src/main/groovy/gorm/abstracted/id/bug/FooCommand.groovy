package gorm.abstracted.id.bug

import grails.validation.Validateable

class FooCommand extends BaseFoo implements Validateable {
    
    static constraints = {
        foo nullable: true
    }
}
