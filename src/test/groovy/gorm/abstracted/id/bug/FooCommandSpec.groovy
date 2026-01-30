package gorm.abstracted.id.bug

import spock.lang.Specification

class FooCommandSpec extends Specification { 
    void "validate"() {
        given:
        def subject = new FooCommand(foo: 'Foo')
        
        when:
        subject.validate()
        
        then:
        !subject.hasErrors()
    }
}
